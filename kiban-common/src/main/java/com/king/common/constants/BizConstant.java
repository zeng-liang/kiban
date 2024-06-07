package com.king.common.constants;

/**
 * @author ZengL
 * @description 业务常量
 * @since 2023-10-30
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
     * 用户默认密码 账户+
     */
    public static final String USERS_DEFAULT_PASSWORD = "123456";
    /**
     * 存储类型常量
     */
    public static final Long UNKNOWN_USER_ID = 0L;
    /**
     * 所有权限标识，开发者角色
     */
    public static final String ALL_PERMISSION_ROLE = "1";

    /**
     * 资源类型
     * MENU菜单，PAGE具体页面，BUTTON按钮，INTERFACE接口
     */
    public static final String MENU = "MENU";
    public static final String PAGE = "PAGE";
    public static final String BUTTON = "BUTTON";
    public static final String INTERFACE = "INTERFACE";

    /**
     * 文件存储方式
     */
    public static final String FILE_LOCAL_STORE_TYPE = "1";
    public static final String FILE_MINIO_STORE_TYPE = "2";

    /**
     * 临时文件后缀
     */
    public static final String FILE_TEMP_SUFFIX = ".kibanTmp";

    /**
     * 文件签名算法
     */
    public final static String SHA3_ALGORITHM = "SHA3";

    /**
     * 字符串0
     */
    public final static String ZERO_STRING = "0";


}
