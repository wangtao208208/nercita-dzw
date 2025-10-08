package com.nercita.llm.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

@Component
public class LangChainClient {

    private final OkHttpClient okHttpClient = new OkHttpClient.Builder()
            .connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS)
            .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)
            .build();

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${app.langchain.base-url:http://127.0.0.1:7861}")
    private String baseUrl; // e.g., http://127.0.0.1:7861

    @Value("${app.langchain.kb-name:crop_varieties}")
    private String kbName;

    @Value("${app.langchain.model:qwen:0.5b}")
    private String model;

    @Value("${app.langchain.temperature:0.7}")
    private double temperature;

    @Value("${app.langchain.top-k:3}")
    private int topK;

    @Value("${app.langchain.score-threshold:2.0}")
    private double scoreThreshold;

    @Value("${app.langchain.prompt-name:default}")
    private String promptName;

    @Value("${app.langchain.return-direct:false}")
    private boolean returnDirect;

    private final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    @PostConstruct
    public void init() {
        System.out.println("LangChainClient 初始化完成，Base URL: " + baseUrl);
    }

    // ================== 同步调用 ==================

    public String chat(String query) {
        return chat(query, new ArrayList<>());
    }

    public String chat(String query, List<Map<String, String>> history) {
        try {
            RequestBody body = RequestBody.create(
                    buildRequestBody(query, false, history),
                    JSON
            );

            Request request = new Request.Builder()
                    .url(baseUrl + "/chat/kb_chat")
                    .post(body)
                    .build();

            try (Response response = okHttpClient.newCall(request).execute()) {
                if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);
                String msg = response.body().string();
                String actualJson = objectMapper.readValue(msg, String.class);
                JsonNode root = objectMapper.readTree(actualJson);
                String content = root.at("/choices/0/message/content").asText();
                return content;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    // ================== 流式调用 ==================

    public void streamChat(String query,
                           Consumer<String> chunkCallback,
                           Runnable onComplete) {  // 新增 onComplete 回调
        streamChat(query, new ArrayList<>(), chunkCallback, onComplete);
    }

    public void streamChat(String query,
                           List<Map<String, String>> history,
                           Consumer<String> chunkCallback,
                           Runnable onComplete) {
        try {
            RequestBody body = RequestBody.create(
                    buildRequestBody(query, true, history),
                    JSON
            );

            Request request = new Request.Builder()
                    .url(baseUrl + "/chat/kb_chat")
                    .post(body)
                    .build();

            okHttpClient.newCall(request).enqueue(new okhttp3.Callback() {
                @Override
                public void onFailure(okhttp3.Call call, IOException e) {
                    chunkCallback.accept("ERROR: " + e.getMessage());
                    if (onComplete != null) onComplete.run(); // 出错也算结束
                }

                @Override
                public void onResponse(okhttp3.Call call, Response response) throws IOException {
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(response.body().byteStream()))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            if (line.startsWith("data:")) {
                                String data = line.substring(5).trim();
                                if (data.equals("[DONE]")) {
                                    // 可选：也可以不发，由 onComplete 发
                                    // chunkCallback.accept(data);
                                } else {
                                    try {
                                        Map<String, Object> json = objectMapper.readValue(data, Map.class);
                                        Object choicesObj = json.get("choices");
                                        if (choicesObj instanceof List) {
                                            List<?> choices = (List<?>) choicesObj;
                                            if (!choices.isEmpty() && choices.get(0) instanceof Map) {
                                                Map<?, ?> choice = (Map<?, ?>) choices.get(0);
                                                Map<?, ?> delta = (Map<?, ?>) choice.get("delta");
                                                if (delta != null && delta.containsKey("content")) {
                                                    String content = (String) delta.get("content");
                                                    if (content != null && !content.isEmpty()) {
                                                        chunkCallback.accept(content);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception e) {
                                        // 解析失败跳过
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        chunkCallback.accept("PARSE_ERROR: " + e.getMessage());
                    } finally {
                        response.close();
                        if (onComplete != null) onComplete.run(); // ✅ 流处理完毕，通知完成
                    }
                }
            });

        } catch (Exception e) {
            chunkCallback.accept("REQUEST_ERROR: " + e.getMessage());
            if (onComplete != null) onComplete.run();
        }
    }

    // ================== 构建请求体 ==================

    private String buildRequestBody(String query, boolean stream, List<Map<String, String>> history) throws JsonProcessingException {
        Map<String, Object> json = new HashMap<>();
        json.put("query", query);
        json.put("mode", "local_kb");
        json.put("kb_name", kbName);
        json.put("top_k", topK);
        json.put("score_threshold", scoreThreshold);
        json.put("history", history);
        json.put("stream", stream);
        json.put("model", model);
        json.put("temperature", temperature);
        json.put("max_tokens", 0);
        json.put("prompt_name", promptName);
        json.put("return_direct", returnDirect);

        return objectMapper.writeValueAsString(json);
    }

    // ================== 工具方法：添加历史 ==================

    public static List<Map<String, String>> addHistory(List<Map<String, String>> history,
                                                       String userMsg,
                                                       String aiMsg) {
        List<Map<String, String>> newHistory = new ArrayList<>(history);
        Map<String, String> h1 = new HashMap<>();
        Map<String, String> h2 = new HashMap<>();
        h1.put("role", "user");
        h1.put("content", userMsg);
        h2.put("role","assistant");
        h2.put("content",aiMsg);
        newHistory.add(h1);
        newHistory.add(h2);
        return newHistory;
    }

    private String getContentFromChunk(String data) {
        try {
            Map<String, Object> json = objectMapper.readValue(data, Map.class);
            Object choicesObj = json.get("choices");
            if (choicesObj!=null && choicesObj instanceof List) {
                List<?> choices = (List<?>) choicesObj;
                if (!choices.isEmpty() && choices.get(0) instanceof Map) {
                    Map<?, ?> choice = (Map<?, ?>) choices.get(0);
                    Map<?, ?> delta = (Map<?, ?>) choice.get("delta");
                    if (delta != null && delta.containsKey("content")) {
                        Object content = delta.get("content");
                        return content == null ? null : content.toString();
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("解析 chunk 失败: " + data);
        }
        return null; // 无内容或解析失败
    }

    public static List<Map<String, String>> newHistory() {
        return new ArrayList<>();
    }
}