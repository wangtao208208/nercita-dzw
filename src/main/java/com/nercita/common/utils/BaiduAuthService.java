package com.nercita.common.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * @Auther: wangl
 * @Date: 2019-02-13 10:22
 * @Description: 获取token类
 */
@Component
public class BaiduAuthService {

    private static final Logger log = LoggerFactory.getLogger(BaiduAuthService.class);

    /**
     * 获取token的Url
     */
    private static String tokenUrl;
    /**
     * 获取token的Url
     */
    private static String APIKey;
    /**
     * 获取token的Url
     */
    private static String SecretKey;

    @Value("${external.baidu.tokenUrl}")
    public void setTokenUrl(String tokenUrl) {
        BaiduAuthService.tokenUrl = tokenUrl;
    }

    @Value("${external.baidu.APIKey}")
    public void setAPIKey(String APIKey) {
        BaiduAuthService.APIKey = APIKey;
    }

    @Value("${external.baidu.SecretKey}")
    public void setSecretKey(String SecretKey) {
        BaiduAuthService.SecretKey = SecretKey;
    }

    /**
     * 获取API访问token
     * 该token有一定的有效期，需要自行管理，当失效时需重新获取.
     *
     * @return 返回示例：
     * {
     * "access_token": "24.460da4889caad24cccdb1fea17221975.2592000.1491995545.282335-1234567",
     * "expires_in": 2592000
     * }
     */
    public static String getAuth() {
        // 获取token地址
        String getAccessTokenUrl = tokenUrl + "?"
                // 1. grant_type为固定参数
                + "grant_type=client_credentials"
                // 2. 官网获取的 API Key
                + "&client_id=" + APIKey
                // 3. 官网获取的 Secret Key
                + "&client_secret=" + SecretKey;
        try {
            URL realUrl = new URL(getAccessTokenUrl);
            // 打开和URL之间的连接
            HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();
//            // 获取所有响应头字段
//            Map<String, List<String>> map = connection.getHeaderFields();
//            // 遍历所有的响应头字段
//            for (String key : map.keySet()) {
//                System.err.println(key + "--->" + map.get(key));
//            }
            // 定义 BufferedReader输入流来读取URL的响应
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String result = "";
            String line;
            while ((line = in.readLine()) != null) {
                result += line;
            }
            JSONObject jsonObject = JSON.parseObject(result);
            String access_token = jsonObject.getString("access_token");
            log.info("--->>>get baidu token success!<<<---[" + access_token + "]");
            return access_token;
        } catch (Exception e) {
            log.error("--->>>get baidu token failed!!!<<<---" + e.getMessage(), e);
        }
        return null;
    }
}
