package com.nercita.framework.web.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * thymeleaf 实现配置文件读取
 *
 * @author wangll
 */
@Service("system")
public class ConfigService {

    @Value(value = "${ftp.downloadUrl}")
    private String downloadUrl;

    public String getDownloadUrl() {
        return downloadUrl;
    }


    private static String downUrl;

    public static String getDownUrl() {
        return downUrl;
    }

    @Value("${ftp.downloadUrl}")
    public void setDownUrl(String downUrl) {
        ConfigService.downUrl = downUrl;
    }
}
