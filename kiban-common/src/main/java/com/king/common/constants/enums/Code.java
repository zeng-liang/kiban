package com.king.common.constants.enums;

/**
 * 响应编码定义
 *
 * @author ZengL
 * @description 编码基本常量
 * @since 2022-11-4
 */
public interface Code {
    int COMM_BASE = 10000000;
    int MODULE_INTER_INC = 10000;
    int MODULE_INNER_INC = 500;

    /**
     * 实例化Code
     *
     * @param code    编码
     * @param name    名称
     * @param message 内容
     * @return Code
     */
    static Code newInstance(final Integer code, final String name, final String message) {
        return new Code() {
            @Override
            public Integer getCode() {
                return code;
            }

            @Override
            public String getMessage() {
                return message;
            }

            @Override
            public String getName() {
                return name;
            }
        };
    }

    /**
     * 编码
     *
     * @return java.lang.Integer
     */
    Integer getCode();

    /**
     * 名称
     *
     * @return java.lang.String
     */
    String getName();

    /**
     * 消息内容
     *
     * @return java.lang.String
     */
    String getMessage();
}
