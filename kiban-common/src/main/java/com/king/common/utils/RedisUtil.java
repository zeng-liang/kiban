package com.king.common.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.SetOperations;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * redis工具类
 *
 * @author ZengL
 */
@Slf4j
@Component
public class RedisUtil {

    private static RedisTemplate<String, String> redisTemplate;
    @Resource
    private RedisTemplate<String, String> stringStringRedisTemplate;

    @PostConstruct
    public void init() {
        redisTemplate = this.stringStringRedisTemplate;
    }

    // ============================key相关的操作=============================

    /**
     * 指定缓存失效时间
     *
     * @param key     键
     * @param timeout 失效时间（秒）
     * @return 结果
     */
    public static boolean expire(String key, long timeout) {
        try {
            if (timeout > 0) {
                redisTemplate.expire(key, timeout, TimeUnit.SECONDS);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 根据key获取过期时间
     *
     * @param key 键（不能为null)
     * @return 过期时间（秒） 返回0代表为永久有效
     */
    public static long getExpire(String key) {
        return redisTemplate.getExpire(key, TimeUnit.SECONDS);
    }

    /**
     * 判断keys其中任意键中是否已存在
     *
     * @param keys 键
     * @return true:存在 false:不存在
     */
    public static boolean existAny(final String... keys) {
        if (keys == null || keys.length == 0) {
            return Boolean.FALSE;
        }
        for (String key : keys) {
            if (redisTemplate.hasKey(key)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    /**
     * 判断keys其中所有键中是否已存在
     * 一个或多个
     *
     * @param keys 键
     * @return true:存在 false:不存在
     */
    public static boolean exist(final String... keys) {
        if (keys == null || keys.length == 0) {
            return Boolean.FALSE;
        }
        for (String key : keys) {
            if (!redisTemplate.hasKey(key)) {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    /**
     * 获取所有键
     *
     * @param pattern 通配符
     * @return set集合
     */
    public static Set<String> keys(String pattern) {
        return redisTemplate.keys(pattern + "*");
    }

    /**
     * 删除缓存
     *
     * @param key 键（支持一个或多个）
     */
    public static void del(String... key) {
        if (key != null && key.length > 0) {
            if (key.length == 1) {
                redisTemplate.delete(key[0]);
            } else {
                redisTemplate.delete((Collection<String>) CollectionUtils.arrayToList(key));
            }
        }
    }

    // ============================String相关的操作=============================

    /**
     * 普通缓存获取
     *
     * @param key 键
     * @return value 值
     */
    public static String get(String key) {
        if (key != null) {
            return redisTemplate.opsForValue().get(key);
        }
        return null;
    }

    /**
     * 普通缓存放入
     *
     * @param key   键
     * @param value 值
     * @return true:成功 false:失败
     */
    public static boolean set(String key, String value) {
        try {
            redisTemplate.opsForValue().set(key, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 普通缓存放入（设置有效时间）
     *
     * @param key   键
     * @param value 值
     * @param time  有效时间（秒）time<=0表示永久有效
     * @return 结果
     */
    public static boolean set(String key, String value, long time) {
        try {
            if (time > 0) {
                redisTemplate.opsForValue().set(key, value, time, TimeUnit.SECONDS);
            } else {
                set(key, value);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 递增
     *
     * @param key   键
     * @param delta 递增因子（大于0）
     * @return 结果
     */
    public static long incr(String key, long delta) {
        if (delta < 0) {
            throw new RuntimeException("递增因子必须大于0");
        }
        return redisTemplate.opsForValue().increment(key, delta);
    }

    /**
     * 递减
     *
     * @param key   键
     * @param delta 递减因子（大于0）
     * @return 结果
     */
    public static long decr(String key, long delta) {
        if (delta < 0) {
            throw new RuntimeException("递减因子必须大于0");
        }
        return redisTemplate.opsForValue().increment(key, -delta);
    }

    // ================================Hash相关的操作=================================

    /**
     * HashGet
     *
     * @param key  键（不能为null）
     * @param item 项（不能为null）
     * @return 值
     */
    public static Object hGet(String key, String item) {
        return redisTemplate.opsForHash().get(key, item);
    }

    /**
     * 获取hashKey对应的所有键值
     *
     * @param key 键
     * @return 对应的多个键值
     */
    public static Map<Object, Object> hmGet(String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    /**
     * HashSet
     *
     * @param key 键
     * @param map 对应多个键值
     * @return true 成功 false 失败
     */
    public static boolean hmSet(String key, Map<String, Object> map) {
        try {
            redisTemplate.opsForHash().putAll(key, map);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * HashSet 并设置时间
     *
     * @param key  键
     * @param map  对应多个键值
     * @param time 时间(秒)
     * @return true成功 false失败
     */
    public static boolean hmSet(String key, Map<String, Object> map, long time) {
        try {
            redisTemplate.opsForHash().putAll(key, map);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 向一张hash表中放入数据,如果不存在将创建
     *
     * @param key   键
     * @param item  项
     * @param value 值
     * @return true 成功 false失败
     */
    public static boolean hSet(String key, String item, Object value) {
        try {
            redisTemplate.opsForHash().put(key, item, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 向一张hash表中放入数据,如果不存在将创建
     *
     * @param key   键
     * @param item  项
     * @param value 值
     * @param time  时间(秒) 注意:如果已存在的hash表有时间,这里将会替换原有的时间
     * @return true 成功 false失败
     */
    public static boolean hSet(String key, String item, Object value, long time) {
        try {
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 删除hash表中的值
     *
     * @param key  键 不能为null
     * @param item 项 可以使多个 不能为null
     */
    public static void hDel(String key, Object... item) {
        redisTemplate.opsForHash().delete(key, item);
    }

    /**
     * 判断hash表中是否有该项的值
     *
     * @param key  键 不能为null
     * @param item 项 不能为null
     * @return true 存在 false不存在
     */
    public static boolean hExist(String key, String item) {
        return redisTemplate.opsForHash().hasKey(key, item);
    }

    /**
     * hash递增 如果不存在,就会创建一个 并把新增后的值返回
     *
     * @param key  键
     * @param item 项
     * @param by   要增加几(大于0)
     * @return 结果
     */
    public static double hIncr(String key, String item, double by) {
        return redisTemplate.opsForHash().increment(key, item, by);
    }

    /**
     * hash递减
     *
     * @param key  键
     * @param item 项
     * @param by   要减少记(小于0)
     * @return 结果
     */
    public static double hDecr(String key, String item, double by) {
        return redisTemplate.opsForHash().increment(key, item, -by);
    }

    // ============================set相关的操作=============================

    /**
     * 根据key获取Set中的所有值
     *
     * @param key 键
     * @return Set中的所有值
     */
    public static Set<String> sGet(String key) {
        try {
            return redisTemplate.opsForSet().members(key);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 根据value从一个set中查询,是否存在
     *
     * @param key   键
     * @param value 值
     * @return true 存在 false不存在
     */
    public static boolean sExist(String key, Object value) {
        try {
            return redisTemplate.opsForSet().isMember(key, value);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 将数据放入set缓存
     *
     * @param key    键
     * @param values 值 可以是多个
     * @return 成功个数
     */
    public static long sSet(String key, String... values) {
        try {
            return redisTemplate.opsForSet().add(key, values);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 将set数据放入缓存
     *
     * @param key    键
     * @param time   时间(秒)
     * @param values 值 可以是多个
     * @return 成功个数
     */
    public static long sSetAndTime(String key, long time, String... values) {
        try {
            Long count = redisTemplate.opsForSet().add(key, values);
            if (time > 0) {
                expire(key, time);
            }
            return count;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 获取set缓存的长度
     *
     * @param key 键
     * @return 缓存长度
     */
    public static long sGetSetSize(String key) {
        try {
            return redisTemplate.opsForSet().size(key);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 移除值为value的
     *
     * @param key    键
     * @param values 值 可以是多个
     * @return 移除的个数
     */
    public static long setRemove(String key, Object... values) {
        try {
            return redisTemplate.opsForSet().remove(key, values);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 获取两个 set 集合的交集
     *
     * @param key1 set集合key1
     * @param key2 set集合key2
     * @return set 集合的交集
     */
    public static Set<String> sInter(String key1, String key2) {
        SetOperations<String, String> opsForSet = redisTemplate.opsForSet();
        return opsForSet.intersect(key1, key2);
    }

    /**
     * 判断是否 set 集合元素
     *
     * @param key   set集合key
     * @param value 元素
     * @return true：是 false：不是
     */
    public static boolean sIsMember(String key, String value) {
        SetOperations<String, String> opsForSet = redisTemplate.opsForSet();
        return opsForSet.isMember(key, value);
    }

    /**
     * 移除并返回集合中的一个随机元素
     *
     * @param key set 集合key
     * @return 随机元素
     */
    public static String sPop(String key) {
        SetOperations<String, String> opsForSet = redisTemplate.opsForSet();
        return opsForSet.pop(key);
    }

    // ===============================list相关的操作=================================

    /**
     * 获取list缓存的内容
     *
     * @param key   键
     * @param start 开始
     * @param end   结束 0 到 -1代表所有值
     * @return 缓存内容
     */
    public static List<String> lGet(String key, long start, long end) {
        try {
            return redisTemplate.opsForList().range(key, start, end);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 获取list缓存的长度
     *
     * @param key 键
     * @return 缓存长度
     */
    public static long lGetListSize(String key) {
        try {
            return redisTemplate.opsForList().size(key);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 通过索引 获取list中的值
     *
     * @param key   键
     * @param index 索引 index>=0时， 0 表头，1 第二个元素，依次类推；index<0时，-1，表尾，-2倒数第二个元素，依次类推
     * @return 结果
     */
    public static Object lGetIndex(String key, long index) {
        try {
            return redisTemplate.opsForList().index(key, index);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 将list放入缓存
     *
     * @param key   键
     * @param value 值
     * @return 结果
     */
    public static boolean lSet(String key, String value) {
        try {
            redisTemplate.opsForList().rightPush(key, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 将list放入缓存
     *
     * @param key   键
     * @param value 值
     * @param time  时间(秒)
     * @return 结果
     */
    public static boolean lSet(String key, String value, long time) {
        try {
            redisTemplate.opsForList().rightPush(key, value);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 将list放入缓存
     *
     * @param key   键
     * @param value 值
     * @return 结果
     */
    public static boolean lSet(String key, List<String> value) {
        try {
            redisTemplate.opsForList().rightPushAll(key, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 将list放入缓存
     *
     * @param key   键
     * @param value 值
     * @param time  时间(秒)
     * @return 结果
     */
    public static boolean lSet(String key, List<String> value, long time) {
        try {
            redisTemplate.opsForList().rightPushAll(key, value);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 根据索引修改list中的某条数据
     *
     * @param key   键
     * @param index 索引
     * @param value 值
     * @return 结果
     */
    public static boolean lUpdateIndex(String key, long index, String value) {
        try {
            redisTemplate.opsForList().set(key, index, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 移除N个值为value
     *
     * @param key   键
     * @param count 移除多少个
     * @param value 值
     * @return 移除的个数
     */
    public static long lRemove(String key, long count, Object value) {
        try {
            return redisTemplate.opsForList().remove(key, count, value);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // ===============================zSet相关的操作=================================

    /**
     * 将数据放入zSet缓存
     *
     * @param key           键
     * @param typedTupleSet 值 通过TypedTuple方式新增数据
     * @return 成功个数
     */
    public static long zAdd(String key, Set<ZSetOperations.TypedTuple<String>> typedTupleSet) {
        try {
            return redisTemplate.opsForZSet().add(key, typedTupleSet);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 将数据放入zSet缓存
     *
     * @param key   键
     * @param value 元素
     * @param score 分值
     * @return 是否成功
     */
    public static boolean zAdd(String key, String value, double score) {
        try {
            return redisTemplate.opsForZSet().add(key, value, score);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 获取 zSet 指定区间的元素
     *
     * @param key   键
     * @param start 起始
     * @param end   结束
     * @return Set集合
     */
    public static Set zRange(String key, long start, long end) {
        Set zSetValue = null;
        try {
            zSetValue = redisTemplate.opsForZSet().range(key, start, end);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return zSetValue;
    }

    /**
     * 倒序获取 zSet 指定区间的元素
     *
     * @param key   键
     * @param start 起始
     * @param end   结束
     * @return Set集合
     */
    public static Set zRevRange(String key, long start, long end) {
        Set zSetValue = null;
        try {
            zSetValue = redisTemplate.opsForZSet().reverseRange(key, start, end);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return zSetValue;
    }

    /**
     * 根据设置的score获取zSet区间值
     *
     * @param key 键
     * @param min 最小值（score）
     * @param max 最大值（score）
     * @return set集合
     */
    public static Set zRangeByScore(String key, double min, double max) {
        Set zSetValue = null;
        try {
            zSetValue = redisTemplate.opsForZSet().rangeByScore(key, min, max);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return zSetValue;
    }

    // ===============================transaction相关的操作=================================

    /**
     * 组装事务
     */
    public static void multi() {
        redisTemplate.multi();
    }

    /**
     * 执行事务
     */
    public static void exec() {
        redisTemplate.exec();
    }

    /**
     * 取消事务
     */
    public static void discard() {
        redisTemplate.discard();
    }

    /**
     * 监控事务
     *
     * @param key 键
     */
    public static void watch(String key) {
        redisTemplate.watch(key);
    }

    //消息队列

    /**
     * 存放消息到队列中
     *
     * @param key   键
     * @param value 值
     * @return 是否成功
     */
    public static boolean lPushMsg(String key, String value) {
        try {
            redisTemplate.opsForList().leftPush(key, value);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * 从消息队列中弹出消息
     *
     * @param key 键
     * @return 消息
     */
    public static String rPopMsg(String key) {
        try {
            return redisTemplate.opsForList().rightPop(key);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 查看消息
     *
     * @param key   键
     * @param start 开始位置
     * @param end   结束位置
     * @return 消息列表
     */
    public static List<String> getMsg(String key, long start, long end) {
        try {
            return redisTemplate.opsForList().range(key, start, end);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
