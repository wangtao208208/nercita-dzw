package com.nercita.common.utils.redisutil;

import org.apache.ibatis.cache.decorators.LoggingCache;

/** 
 * @Description 为mybatis-redis加入日志功能
 */
public class LoggingRedisCache extends LoggingCache
{
	// <cache eviction="LRU" type="common.redis.LoggingRedisCache" />
	public LoggingRedisCache(String id)
	{
		super(new MybatisRedisCache(id));
	}

}
