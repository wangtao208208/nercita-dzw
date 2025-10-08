package com.nercita.platform.controller.front;

import com.nercita.llm.client.LangChainClient;
import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * AI 接口控制器：提供同步和流式问答接口
 */
@Controller
@RequestMapping("/ai")
public class ChatController{

    @Autowired
    private LangChainClient langChainClient;
    private String prefix = "front/llmchat";

    // ================== 1. 同步问答接口 ==================

    @GetMapping()
    public String index() {
        return prefix+"/index";
    }

    /**
     * 同步问答（非流式）
     * GET /ai/chat?query=病虫害
     */
    @GetMapping("/chat")
    @ResponseBody
    public String chat(@RequestParam String query) {
        return langChainClient.chat(query);
    }

    /**
     * 同步问答（支持传入历史记录）
     * POST /ai/chat
     * Body: { "query": "病虫害", "history": [...] }
     */
    @PostMapping("/chat")
    public String chat(@RequestBody Map<String, Object> request) {
        String query = request.get("query").toString();
        List<Map<String, String>> history = (List<Map<String, String>>) request.get("history");
        if (history == null) {
            history = new ArrayList<>();
        }
        return langChainClient.chat(query, history);
    }

    // ================== 2. 流式问答接口（SSE） ==================

    /**
     * 流式问答（Server-Sent Events）
     * GET /ai/stream?query=病虫害
     * 前端可通过 EventSource 接收逐字输出
     */
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamChat(@RequestParam String query) {
        SseEmitter emitter = new SseEmitter(60_000L); // 设置超时时间（可适当调整）

        // 启动异步线程
        new Thread(() -> {
            try {
                langChainClient.streamChat(
                        query,
                        chunk -> {
                            try {
                                // 避免发送空或控制字符
                                if ("[DONE]".equals(chunk)) return; // 不重复发送
                                emitter.send(SseEmitter.event().data(chunk));
                            } catch (IOException e) {
                                emitter.completeWithError(e);
                            }
                        },
                        () -> {  // onComplete 回调
                            try {
                                emitter.send(SseEmitter.event().data("[DONE]"));
                                emitter.complete(); // 显式关闭 emitter
                            } catch (IOException e) {
                                emitter.completeWithError(e);
                            }
                        }
                );

            } catch (Exception e) {
                try {
                    emitter.send(SseEmitter.event().data("服务错误: " + e.getMessage()));
                } catch (IOException ex) {
                }
                emitter.completeWithError(e);
            }
        }).start();

        return emitter;
    }

    /**
     * 流式问答（支持传入历史记录）
     * POST /ai/stream
     * Body: { "query": "病虫害", "history": [...] }
     */
    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamChat(@RequestBody Map<String, Object> request) {
        String query = (String) request.get("query");
        if (query == null || query.trim().isEmpty()) {
            throw new IllegalArgumentException("query 不能为空");
        }

        @SuppressWarnings("unchecked")
        List<Map<String, String>> history = (List<Map<String, String>>) request.get("history");
        if (history == null) {
            history = new ArrayList<>();
        }

        // 创建 SseEmitter，设置超时时间（可选）
        SseEmitter emitter = new SseEmitter(30_000L); // 30秒超时，可根据需要调整

        // 设置超时回调
        emitter.onTimeout(() -> {
            try {
                emitter.send(SseEmitter.event()
                        .name("error")
                        .data("SSE 连接超时"));
            } catch (IOException e) {
                e.printStackTrace();
                // 日志可选：log.warn("发送超时消息失败", e);
            } finally {
                emitter.complete();
            }
        });

        // 设置错误回调
        emitter.onError((e) -> {
            try {
                emitter.send(SseEmitter.event()
                        .name("error")
                        .data("服务器错误: " + e.getMessage()));
            } catch (IOException ex) {
                // 忽略
            } finally {
                emitter.complete();
            }
        });

        // 设置完成回调（可选）
        emitter.onCompletion(() -> {
            // 可用于清理资源
        });

        // 异步处理流式响应
        List<Map<String, String>> finalHistory = history;
        new Thread(() -> {
            try {
                // ✅ 关键：传入 onComplete 回调，在流结束时发送 [DONE] 并关闭
                langChainClient.streamChat(
                        query,
                        finalHistory,
                        chunk -> {
                            try {
                                emitter.send(SseEmitter.event().data(chunk));
                            } catch (IOException e) {
                                emitter.completeWithError(e);
                            }
                        },
                        () -> {  // ✅ onComplete 回调
                            try {
                                emitter.send(SseEmitter.event().name("done").data("[DONE]"));
                            } catch (IOException e) {
                                // 忽略或日志
                                e.printStackTrace();
                            } finally {
                                emitter.complete(); // ✅ 流结束，关闭连接
                            }
                        }
                );

            } catch (Exception e) {
                try {
                    emitter.send(SseEmitter.event().name("error").data("服务错误: " + e.getMessage()));
                } catch (IOException ex) {
                    // 忽略
                } finally {
                    emitter.completeWithError(e);
                }
            }
        }).start();

        return emitter;
    }

    // ================== 3. 健康检查 ==================

    /**
     * 健康检查
     */
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}