package com.king.common.constants;

/**
 * @author: ZengL
 * @description redis的key定义常量
 * @since 2024-3-28
 */
public class RedisConstant {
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
     * 邮箱登陆key前缀
     */
    public static final String LOGIN_EMAIL_CAPTCHA = "login:email_%s";
    /**
     * 手机号登陆key前缀
     */
    public static final String LOGIN_MOBILE_CAPTCHA = "login:mobile_%s";
    /**
     * 文件存储相关key
     */
    public static final String FILE_STORAGE_TYPE = "file:fileStorageType";
    public static final String FILE_DESK_CAPACITY = "file:deskCapacity";
    public static final String FILE_UPLOAD_DIR = "file:uploadDir";
    public static final String FILE_SHARE_DIR = "file:shareDir";
    public static final String FILE_BACKUP_DIR = "file:backupDir";
    public static final String FILE_TEMP_DIR = "file:tempDir";
    public static final String FILE_SYSTEM_DIR = "file:systemDir";
}
