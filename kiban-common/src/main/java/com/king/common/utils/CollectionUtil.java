package com.king.common.utils;

import com.alibaba.fastjson.JSON;
import org.springframework.cglib.beans.BeanMap;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 集合复制工具类
 *
 * @author ZengL
 */
public class CollectionUtil {

    /**
     * 修改集合中的数据类型
     *
     * @param list   list
     * @param tClass 类
     * @param <T>    泛型
     * @return 要转换的类型
     */
    public static <T> List<T> copyList(List<T> list, Class<T> tClass) {
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList<>();
        }
        return JSON.parseArray(JSON.toJSONString(list), tClass);
    }

    /**
     * map转换为object
     *
     * @param map map
     * @return object
     */
    public static Object copyMap(Map<Object, Object> map) {
        return JSON.parseObject(JSON.toJSONString(map));

    }

    /**
     * 将对象装换为map
     *
     * @param bean bean
     * @return map
     */
    public static <T> Map<String, Object> beanToMap(T bean) {
        Map<String, Object> map = new HashMap<>(16);
        if (bean != null) {
            BeanMap beanMap = BeanMap.create(bean);
            for (Object key : beanMap.keySet()) {
                map.put(key + "", beanMap.get(key));
            }
        }
        return map;
    }


    /**
     * 将List<T>转换为List<Map<String, Object>>
     *
     * @param objList objList
     * @return List<Map < String, Object>>
     */
    public static <T> List<Map<String, Object>> objectsToMaps(List<T> objList) {
        List<Map<String, Object>> list = new ArrayList<>(objList.size());
        if (objList.size() > 0) {
            Map<String, Object> map;
            T bean;
            for (T t : objList) {
                bean = t;
                map = beanToMap(bean);
                list.add(map);
            }
        }
        return list;
    }

}
