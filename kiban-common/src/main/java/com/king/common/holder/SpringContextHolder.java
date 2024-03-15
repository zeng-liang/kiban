package com.king.common.holder;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * 这个类可以直接获取spring 配置文件中引用（注入）到所有的bean对象
 *
 * @author ZengL
 **/
@Component
public class SpringContextHolder implements ApplicationContextAware {

    private static ApplicationContext applicationContextHope = null;

    /***
     * 根据name获取bean
     * @param name 名称
     * @return bean
     */
    public static Object getBean(String name) {
        return applicationContextHope.getBean(name);
    }

    /***
     * 根据class获取bean
     * @param tClass 类型
     * @param <T> 泛型
     * @return bean
     */
    public static <T> T getBean(Class<T> tClass) {
        return applicationContextHope.getBean(tClass);
    }

    /***
     * 根据name，指定class返回Bean
     * @param name 名称
     * @param tClass 类型
     * @param <T> 泛型
     * @return bean
     */
    public static <T> T getBean(String name, Class<T> tClass) {
        return applicationContextHope.getBean(name, tClass);
    }

    /***
     * 重写
     * @param applicationContext 上下文
     * @throws BeansException 异常
     */
    @Override
    public void setApplicationContext(@NotNull ApplicationContext applicationContext) throws BeansException {
        if (applicationContextHope == null) {
            applicationContextHope = applicationContext;
        }
    }
}