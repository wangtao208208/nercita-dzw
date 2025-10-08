package com.nercita.common.utils.redisutil;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/**
 * 支持的缓存 business type 新增加的类型需要先配置在这里 否则抛出 SYSTEM_INVALID_BUSINESS_TYPE 异常
 */
public class BusinessType {
	private static Map<String, String> typeMap = new HashMap<>();

	// 反射机制获取所有的 BusinessType，并放入 typeMap中
	static {
		Field[] fields = BusinessType.class.getFields();
		for (Field field : fields) {
			try {
				typeMap.put(field.getName(), String.valueOf(field.get(field.getName())));
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}
	}

	public static boolean isLegalBusinessType(String businessType) {
		return typeMap.containsKey(businessType);
	}
}
