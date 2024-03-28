package com.king.common.constants;

/**
 * @author ZengL
 * @since: 2023/10/30
 * @description: 常量
 */
public class BizConstant {

    /**
     * 默认普通用户角色
     */
    public static final Long REGULAR_USERS_ROLE = 2L;
    /**
     * 默认用户组
     */
    public static final Long REGULAR_USERS_GROUP = 1L;
    /**
     * 用户默认密码
     */
    public static final String USERS_DEFAULT_PASSWORD = "123456";
    /**
     * 存储类型常量
     */
    public static final Long UNKNOWN_USER_ID = 0L;
    /**
     * 存储类型key前缀
     */
    public static final String FILE_STORE_TYPE = "fileStoreType:%s";
    /**
     * 验证码存储key前缀
     */
    public static final String CAPTCHA_INFO = "captchaInfo:%s";
    /**
     * 用户token存储key前缀
     */
    public static final String LOGIN_INFO = "loginInfo:%s";
    /**
     * 资源权限存储key前缀
     * 角色_请求方式：url
     */
    public static final String AUTHORITIES_INFO = "authorityInfo:role_%s:method_%s";
    /**
     * 所有权限标识，开发者角色
     */
    public static final String ALL_PERMISSION_ROLE = "1";

}
