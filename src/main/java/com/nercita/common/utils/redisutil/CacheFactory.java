package com.nercita.common.utils.redisutil;

import org.apache.commons.lang.StringUtils;


/**
 * 目前只支持创建cacheType:redis cache 
 * 通过CacheFactory 屏蔽不同cache的实现细节
 */
public class CacheFactory {
	private static final String DEFAULT_CACHE = "redis";
	private static final String DEFAULT_BUSINESSTYPE = "njtg";
	
	public static CacheService createCache()  {
		return createCache(DEFAULT_CACHE, DEFAULT_BUSINESSTYPE);
	}
	/*
	public static CacheService createCache(String businessType)  {
		return createCache(DEFAULT_CACHE, businessType);
	}
	*/
	public static CacheService createCache(String cacheType, String businessType) {
		CacheService cacheService;

		if (!StringUtils.equals(cacheType, DEFAULT_CACHE)){
			//
			System.out.println("创建缓存管理器失败");
			//throw new Exception("创建缓存管理器失败");
		}
		cacheService = new RedisCacheService(businessType);

		return cacheService;
	}

}
