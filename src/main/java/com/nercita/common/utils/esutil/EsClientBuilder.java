package com.nercita.common.utils.esutil;

import org.elasticsearch.client.Client;
import org.elasticsearch.client.transport.TransportClient;
import org.elasticsearch.common.settings.Settings;
import org.elasticsearch.common.transport.InetSocketTransportAddress;
import org.elasticsearch.transport.client.PreBuiltTransportClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.InetAddress;

@Component
public class EsClientBuilder {

    private static TransportClient client;
    private static String HOST;
    // http请求的端口是9200，客户端是9300
    private static Integer PORT;

    public static String getHOST() {
        return HOST;
    }
    @Value(value = "${elasticsearch.host}")
    public void setHOST(String HOST) {
        EsClientBuilder.HOST = HOST;
    }

    public static Integer getPORT() {
        return PORT;
    }
    @Value(value = "${elasticsearch.port}")
    public void setPORT(Integer PORT) {
        EsClientBuilder.PORT = PORT;
    }

    private final static Logger logger = LoggerFactory.getLogger(EsClientBuilder.class);

    public Client init() {
        try {
            if (client == null) {
                client = new PreBuiltTransportClient(Settings.EMPTY)
                        .addTransportAddress(new InetSocketTransportAddress(InetAddress.getByName(HOST), PORT));
            }
            return client;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}