package com.nercita.common.utils.redisutil;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 根据businessType返回指定的businessType，如果没有定义businessType，抛出SYSTEM_INVALID_CACHE_TYPE
 */
public class RedisCacheService implements CacheService
{
	private static final String JEDIS_PROJECT = "insure";
	private static ConcurrentHashMap<String, ShareJedisManager> cacheMap = new ConcurrentHashMap<String, ShareJedisManager>();

	private ShareJedisManager jedisMgr = null;

	public RedisCacheService(String businessType) 
	{
		if(BusinessType.isLegalBusinessType(businessType)){
			System.out.println("缓存初始化失败");
		}
		
		jedisMgr = cacheMap.get(businessType);
		if (jedisMgr == null)
		{
			synchronized (RedisCacheService.class)
			{
				jedisMgr = new ShareJedisManager(JEDIS_PROJECT, businessType);
				cacheMap.put(businessType, jedisMgr);
			}
		}
	}

	@Override
	public Object setString(String key, String value, int seconds)
	{
		return jedisMgr.setString(key, value, seconds);
	}

	@Override
	public String getString(String key)
	{
		return jedisMgr.getString(key);
	}

	@Override
	public Object getObject(String key)
	{
		return jedisMgr.getObject(key);
	}

	@Override
	public Object hset(String mapname, String key, String value, int seconds)
	{
		return jedisMgr.hset(mapname, key, value, seconds);
	}

	@Override
	public String hget(String mapname, String key)
	{
		return jedisMgr.hget(mapname, key);
	}

	@Override
	public Set<String> hkeys(String mapname)
	{
		return jedisMgr.hkeys(mapname);
	}

	@Override
	public List<String> hvals(String mapname)
	{
		return jedisMgr.hvals(mapname);
	}

	@Override
	public Map<String, String> hgetAll(String mapname)
	{
		return jedisMgr.hgetAll(mapname);
	}

	@Override
	public Boolean hexists(String mapname, String key)
	{
		return jedisMgr.hexists(mapname, key);
	}

	@Override
	public Long hlen(String mapname)
	{
		return jedisMgr.hlen(mapname);
	}

	@Override
	public Long hdel(String mapname, String key)
	{
		return jedisMgr.hdel(mapname, key);
	}

	@Override
	public Long incr(String key)
	{
		return jedisMgr.incr(key);
	}

	@Override
	public Long incr(String key, int seconds)
	{
		return jedisMgr.incr(key, seconds);
	}

	@Override
	public Long incrBy(String key, long increment)
	{
		return jedisMgr.incrBy(key, increment);
	}

	@Override
	public Long decr(String key)
	{
		return jedisMgr.decr(key);
	}

	@Override
	public Object delValue(String key)
	{
		return jedisMgr.delValue(key);
	}

	@Override
	public String getSet(String key, String value)
	{
		return jedisMgr.getSet(key, value);
	}

	@Override
	public Long setnx(String key, String value)
	{
		return jedisMgr.setnx(key, value);
	}

	@Override
	public Long expire(String key, int seconds)
	{
		return jedisMgr.expire(key, seconds);
	}
	
	@Override
	public boolean lock(String key){
		return jedisMgr.setnx(key, "true") == 1;
	}
	
	@Override
	public boolean lock(String key, int seconds) {
		// TODO Auto-generated method stub
		return jedisMgr.setnx(key, "true", seconds) == 1;
	}
	
	@Override
	public void unlock(String key){
		jedisMgr.delValue(key);
	}
	
	@Override
	public Object zadd(String zsetname, double score, String member, int seconds) {
		return jedisMgr.zadd(zsetname, score, member, seconds);
	}

	@Override
	public Set<String> zrange(String zsetname, long startindex, long endindex) {
		return jedisMgr.zrange(zsetname, startindex, endindex);
	}
	
	@Override
	public Set<String> zrangeByScore(String zsetname, long startindex, long endindex) {
		return jedisMgr.zrangeByScore(zsetname, startindex, endindex);
	}

	@Override
	public Set<String> zrevrangeByScore(String zsetname, double max, double min, int offset, int count){
		return jedisMgr.zrevrangeByScore(zsetname, max, min, offset, count);
	}

	@Override
	public Long zcard(String zsetname) {
		return jedisMgr.zcard(zsetname);
	}

	@Override
	public Object zrem(String zsetname, String member) {
		return jedisMgr.zrem(zsetname, member);
	}

	@Override
	public Set<String> zrevrange(String zsetname, long startindex, long endindex) {
		return jedisMgr.zrevrange(zsetname, startindex, endindex);
	}
	
	@Override
	public Object zremrangeByScore(String zsetname, long min, long max) {
		return jedisMgr.zremrangeByScore(zsetname, min, max);
	}
	/****************************************************** List ***********************************************************/
	/**
	 * 在名称为key的list头添加一个值为value的 元素
	 */
	@Override
	public Object lpush(final String listname, final String value, final int seconds) {
		return jedisMgr.lpush(listname, value, seconds);
	}

	/**
	 * 在名称为key的list尾添加一个值为value的元素
	 */
	@Override
	public Object rpush(final String listname, final String value, final int seconds) {
		return jedisMgr.rpush(listname, value, seconds);
	}

	/**
	 * 返回名称为key的list的长度
	 */
	@Override
	public long llen(final String listname) {
		return jedisMgr.llen(listname);
	}

	/**
	 * 返回名称为key的list中start至end之间的元素（下标从0开始，下同）
	 */
	@Override
	public List<String> lrange(final String listname, final long start, final long end) {
		return jedisMgr.lrange(listname, start, end);
	}

	/**
	 * 截取名称为key的list，保留start至end之间的元素
	 */
	@Override
	public String ltrim(final String listname, final long start, final long end) {
		return jedisMgr.ltrim(listname, start, end);
	}

	/**
	 * 返回名称为key的list中index位置的元素
	 */
	@Override
	public String lindex(final String listname, final long index) {
		return jedisMgr.lindex(listname, index);
	}

	/**
	 * 给名称为key的list中index位置的元素赋值为value
	 */
	@Override
	public Object lset(final String listname, final long index, final String value, final int seconds) {
		return jedisMgr.lset(listname, index, value, seconds);
	}

	/**
	 * 删除count个名称为key的list中值为value的元素。 count为0，删除所有值为value的元素， count>0
	 * 从头至尾删除count个值为value的元素， count<0从尾到头删除|count|个值为value的元素。
	 */
	@Override
	public Object lrem(final String listname, final long count, final String value) {
		return jedisMgr.lrem(listname, count, value);
	}

	/**
	 * 返回并删除名称为key的list中的首元素
	 */
	@Override
	public String lpop(final String listname) {
		return jedisMgr.lpop(listname);
	}

	/**
	 * 返回并删除名称为key的list中的尾元素
	 */
	@Override
	public String rpop(final String listname) {
		return jedisMgr.rpop(listname);
	}

	/**
	 * lpop 命令的block版本。即 当timeout为0时，若遇到名称为key i的list不存在或该list为空，则命令结束。 如果
	 * timeout>0，则遇到上述情况时，等待timeout秒，如果问题没有解决，则对key i+1开始的list执行pop操作。
	 */
	@Override
	public List<String> blpop(final int timeout, final String listname) {
		return jedisMgr.blpop(timeout, listname);
	}

	/**
	 * rpop的block版本。即 当timeout为0时，若遇到名称为key i的list不存在或该list为空，则命令结束。 如果
	 * timeout>0，则遇到上述情况时，等待timeout秒，如果问题没有解决，则对key i+1开始的list执行pop操作。
	 */
	@Override
	public List<String> brpop(final int timeout, final String listname) {
		return jedisMgr.brpop(timeout, listname);
	}
}
