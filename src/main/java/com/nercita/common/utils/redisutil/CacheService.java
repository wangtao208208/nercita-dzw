package com.nercita.common.utils.redisutil;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface CacheService {

	/**
	 * 保存缓存值
	 * @param key	键值
	 * @param value	待缓存值
	 * @param seconds 缓存值有效时间
	 * @return NULl
	 */
	public Object setString(String key, String value, int seconds);
	/**
	 * 查询缓存值
	 * @param key	键值
	 * @return
	 */
	public String getString(String key);
	/**
	 * 查询缓存对象
	 * @param key	键值
	 * @return
	 */
	public Object getObject(String key);
	/**
	 * 缓存hash数据
	 * @param mapname
	 * @param key
	 * @param value
	 * @param seconds
	 * @return
	 */
	public Object hset(String mapname, String key,
			String value, int seconds);
	/**
	 * 查询hash数据中的指定值
	 * @param mapname
	 * @param key
	 * @return
	 */
	public String hget(String mapname, String key);
	/**
	 * 查询hash数据的所有key值
	 * @param mapname
	 * @return
	 */
	public Set<String> hkeys(String mapname);
	/**
	 * 查询hash数据的所有value值
	 * @param mapname
	 * @return
	 */
	public List<String> hvals(String mapname);
	/**
	 * 查询所有hash数据
	 * @param mapname
	 * @return
	 */
	public Map<String, String> hgetAll(String mapname);
	/**
	 * 判断hash数据中是否存在某个key
	 * @param mapname
	 * @param key
	 * @return
	 */
	public Boolean hexists(String mapname, String key);
	/**
	 * 查询hash数据中的key值个数
	 * @param mapname
	 * @return
	 */
	public Long hlen(String mapname);
	/**
	 * 删除hash数据中的指定key值
	 * @param mapname
	 * @param key
	 * @return
	 */
	public Long hdel(String mapname, String key);
	/**
	 * 自增
	 * @param key
	 * @return
	 */
	public Long incr(String key);
	/**
	 * 自增并设定该键值的有效期
	 * @param key
	 * @param seconds
	 * @return
	 */
	public Long incr(String key, int seconds);
	/**
	 * 按增量自增
	 * @param key
	 * @param increment
	 * @return
	 */
	public Long incrBy(String key, long increment);
	/**
	 * 自减
	 * @param key
	 * @return
	 */
	public Long decr(String key);
	
	/**
	 * 删除指定key值
	 * @param key
	 * @return
	 */
	public Object delValue(String key);
	/**
	 * 保存缓存值
	 * @param key
	 * @param value
	 * @return	旧值
	 */
	public String getSet(String key, String value);
	/**
	 * 当key值不存在时保存缓存值
	 * @param key
	 * @param value
	 * @return	0-key值已存在,1-操作之前key值不存在，此次保存成功
	 */
	public Long setnx(String key, String value);
	/**
	 * 设定指定值的有效期
	 * @param key	键值
	 * @param seconds	有效期，单位秒
	 * @return
	 */
	public Long expire(String key, int seconds);
	/**
	 * 锁定指定key
	 * @param key
	 * @return 锁定成功返回ture，已经被锁定过或锁定失败返回false
	 */
	public boolean lock(String key);
	/**
	 * 指定时间内锁定指定key
	 * @param key
	 * @param seconds
	 * @return
	 */
	public boolean lock(String key, int seconds);
	/**
	 * 解锁
	 * @param key
	 */
	public void unlock(String key);
	
	
	public Object zadd(String zsetname, double score, String member, int seconds);
	
	public Set<String> zrange(String zsetname, long startindex, long endindex);
	
	public Set<String> zrevrange(String zsetname, long startindex, long endindex);
	
	public Set<String> zrangeByScore(String zsetname, long startindex, long endindex);

	public Set<String> zrevrangeByScore(String zsetname, double max, double min, int offset, int count);

	public Long zcard(String zsetname);
	
	public Object zrem(String zsetname, String member);
	
	public Object zremrangeByScore(String zsetname, long min, long max);
	
	/****************************************************** List ***********************************************************/
	/**
	 * 在名称为key的list头添加一个值为value的 元素
	 */
	public Object lpush(final String listname, final String value, final int seconds);

	/**
	 * 在名称为key的list尾添加一个值为value的元素
	 */
	public Object rpush(final String listname, final String value, final int seconds);

	/**
	 * 返回名称为key的list的长度
	 */
	public long llen(final String listname);

	/**
	 * 返回名称为key的list中start至end之间的元素（下标从0开始，下同）
	 */
	public List<String> lrange(final String listname, final long start, final long end);

	/**
	 * 截取名称为key的list，保留start至end之间的元素
	 */
	public String ltrim(final String listname, final long start, final long end);

	/**
	 * 返回名称为key的list中index位置的元素
	 */
	public String lindex(final String listname, final long index);

	/**
	 * 给名称为key的list中index位置的元素赋值为value
	 */
	public Object lset(final String listname, final long index, final String value, final int seconds);

	/**
	 * 删除count个名称为key的list中值为value的元素。 count为0，删除所有值为value的元素， count>0
	 * 从头至尾删除count个值为value的元素， count<0从尾到头删除|count|个值为value的元素。
	 */
	public Object lrem(final String listname, final long count, final String value);

	/**
	 * 返回并删除名称为key的list中的首元素
	 */
	public String lpop(final String listname);

	/**
	 * 返回并删除名称为key的list中的尾元素
	 */
	public String rpop(final String listname);

	/**
	 * lpop 命令的block版本。即 当timeout为0时，若遇到名称为key i的list不存在或该list为空，则命令结束。 如果
	 * timeout>0，则遇到上述情况时，等待timeout秒，如果问题没有解决，则对key i+1开始的list执行pop操作。
	 */
	public List<String> blpop(final int timeout, final String listname);

	/**
	 * rpop的block版本。即 当timeout为0时，若遇到名称为key i的list不存在或该list为空，则命令结束。 如果
	 * timeout>0，则遇到上述情况时，等待timeout秒，如果问题没有解决，则对key i+1开始的list执行pop操作。
	 */
	public List<String> brpop(final int timeout, final String listname);

}
