package com.nercita.common.utils.redisutil;

import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.JedisShardInfo;
import redis.clients.jedis.ShardedJedisPool;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * redis切片集群管理
 * File name : ShardJedisManager.java
 */
public class ShareJedisFactory {

    // 最大活动连接
    private static int maxActive;
    // 最大
    private static int maxIdle;
    // 最长等待时间
    private static int maxWait;
    // 服务器地址
    private static String hosts = "192.168.234.131:6379";
    // 密码
    private static String password;

    private static class LazyHolder {
        private static final ShareJedisFactory INSTANCE = new ShareJedisFactory();
    }

    private Map<String, ShardedJedisPool> shardedJedisPoolMap = new HashMap<String, ShardedJedisPool>();

    private ShareJedisFactory() {
        initShardJedis();
    }

    public static ShareJedisFactory getInstance() {
        return LazyHolder.INSTANCE;
    }

    /**
     * 初始化切片集群 ShardJedisManager.initShardJedis()<BR>
     */
    private void initShardJedis() {
        HashMap<String, ShardedJedisPool> redisConnectionMap = new HashMap<String, ShardedJedisPool>();

        JedisPoolConfig config = new JedisPoolConfig();
        config.setMaxTotal(200 + 100);
        config.setMaxIdle(100);
        config.setMaxWaitMillis(1000);
        config.setTestOnBorrow(false);
        if (hosts == null) {

        } else {
            List<JedisShardInfo> jedisShardInfos = new ArrayList<JedisShardInfo>();
            String[] hoststr = hosts.split("#");
            JedisShardInfo jsi;
            String[] hostarrt = null;
            for (String host : hoststr) {
                hostarrt = host.split(":");
                jsi = new JedisShardInfo(hostarrt[0].trim(), Integer.parseInt(hostarrt[1].trim()));
//                // 设置Redis的密码
//                if (redisPassword != null) {
//                    jsi.setPassword(redisPassword);
//                }
                jedisShardInfos.add(jsi);
            }
            ShardedJedisPool pool = new ShardedJedisPool(config, jedisShardInfos);
            redisConnectionMap.put("JedisPool", pool);
        }
        this.shardedJedisPoolMap = redisConnectionMap;
    }

    /**
     * 获取某个节点的切片集群 ShardJedisManager.getShardedJedisPool()
     *
     * @param nodeId
     * @return 切片集群池
     */
    public ShardedJedisPool getShardedJedisPool(String nodeId) {
        return shardedJedisPoolMap.get(nodeId);
    }
}
