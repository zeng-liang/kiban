package com.king.system.core.auth.shiro;

import com.king.system.core.auth.filter.JwtAuthFilter;
import com.king.system.core.auth.jwt.JwtTokenUtil;
import com.king.system.core.properties.AuthProperties;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.shiro.mgt.DefaultSecurityManager;
import org.apache.shiro.mgt.DefaultSessionStorageEvaluator;
import org.apache.shiro.mgt.DefaultSubjectDAO;
import org.apache.shiro.spring.LifecycleBeanPostProcessor;
import org.apache.shiro.spring.security.interceptor.AuthorizationAttributeSourceAdvisor;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.aop.framework.autoproxy.DefaultAdvisorAutoProxyCreator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Import;

import javax.servlet.Filter;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Shiro 配置
 * <p>
 * Apache Shiro 核心通过 Filter 来实现，就好像SpringMvc 通过DispatchServlet 来主控制一样。
 * 既然是使用 Filter 一般也就能猜到，是通过URL规则来进行过滤和权限校验，所以我们需要定义一系列关于URL的规则和访问权限。
 *
 * @author ZengL
 */
@Slf4j
@Configuration
@Import(AuthProperties.class)
public class ShiroConfig {

    public static final String JWT = "jwt";
    /**
     * anon:无需认证就可以访问
     * authc:必须认证了才能访问
     * user:必须拥有 记住我 功能才能用
     * role：拥有某个角色权限才嫩访问
     */
    public static final String ANON = "anon";
    public static final String ALL_PATH_KEY = "/**";

    /**
     * 安全管理器
     * 组合了登陆 登出 权限 session的处理，重要
     *
     * @param shiroRealm realm
     * @return 管理器
     */
    @Bean
    public DefaultWebSecurityManager securityManager(ShiroRealm shiroRealm) {
        DefaultWebSecurityManager securityManager = new DefaultWebSecurityManager();
        securityManager.setRealm(shiroRealm);
        // 关闭shiro自带的session
        DefaultSubjectDAO subjectDAO = new DefaultSubjectDAO();
        DefaultSessionStorageEvaluator defaultSessionStorageEvaluator = new DefaultSessionStorageEvaluator();
        defaultSessionStorageEvaluator.setSessionStorageEnabled(false);
        subjectDAO.setSessionStorageEvaluator(defaultSessionStorageEvaluator);
        securityManager.setSubjectDAO(subjectDAO);
        return securityManager;
    }

    /**
     * 自定义权限过滤器
     *
     * @param authProperties  配置类
     * @param securityManager 安全管理器
     * @return 权限过滤配置
     */
    @Bean
    public ShiroFilterFactoryBean shiroFilter(AuthProperties authProperties, DefaultSecurityManager securityManager) {
        ShiroFilterFactoryBean shiroFilterFactoryBean = new ShiroFilterFactoryBean();
        //调用我们自己配置的安全管理器
        shiroFilterFactoryBean.setSecurityManager(securityManager);

        Map<String, Filter> filters = shiroFilterFactoryBean.getFilters();
        // 添加自己的过滤器并且取名为jwt
        filters.put(JWT, new JwtAuthFilter());
        //设置过滤器连中的过滤器
        shiroFilterFactoryBean.setFilters(filters);

        //鉴权过滤
        Map<String, String> filterChainDefinitionMap = new LinkedHashMap<>();
        // 获取到不需要鉴权的路径
        if (authProperties.getIgnores() != null) {
            List<String> ignores = Arrays.asList(authProperties.getIgnores());
            if (CollectionUtils.isNotEmpty(ignores)) {
                ignores.forEach(e -> filterChainDefinitionMap.put(e, ANON));
            }
        }
        // 过滤链定义，从上向下顺序执行，过滤器放在最下边
        filterChainDefinitionMap.put(ALL_PATH_KEY, JWT);
        shiroFilterFactoryBean.setFilterChainDefinitionMap(filterChainDefinitionMap);
        return shiroFilterFactoryBean;
    }


    @Bean
    @DependsOn("lifecycleBeanPostProcessor")
    public DefaultAdvisorAutoProxyCreator getDefaultAdvisorAutoProxyCreator() {
        DefaultAdvisorAutoProxyCreator defaultAdvisorAutoProxyCreator = new DefaultAdvisorAutoProxyCreator();
        // 强制使用cglib，防止重复代理和可能引起代理出错的问题
        defaultAdvisorAutoProxyCreator.setProxyTargetClass(true);
        return defaultAdvisorAutoProxyCreator;
    }

    @Bean
    public LifecycleBeanPostProcessor lifecycleBeanPostProcessor() {
        return new LifecycleBeanPostProcessor();
    }


    /**
     * 开启Shiro注解模式，可以在Controller中的方法上添加注解
     *
     * @param securityManager 管理器
     * @return advisor
     */
    @Bean
    public AuthorizationAttributeSourceAdvisor authorizationAttributeSourceAdvisor(DefaultWebSecurityManager securityManager) {
        AuthorizationAttributeSourceAdvisor advisor = new AuthorizationAttributeSourceAdvisor();
        advisor.setSecurityManager(securityManager);
        return advisor;
    }

    @Bean
    public ShiroRealm getShiroRealm() {
        return new ShiroRealm();
    }


    /**
     * jwt工具类
     *
     * @param authProperties 配置项
     * @return jwt工具
     */
    @Bean
    public JwtTokenUtil getJwtUtil(AuthProperties authProperties) {
        return new JwtTokenUtil(authProperties);
    }

}
