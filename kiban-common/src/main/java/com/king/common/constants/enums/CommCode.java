package com.king.common.constants.enums;

/**
 * 常用响应编码定义
 *
 * @author ZengL
 * @description 编码常量
 * @since 2022/11/4
 */
public enum CommCode implements Code {
    /*系统错误码 10000000 ~ 10000500*/
    SUCCESS(COMM_BASE, "comm.success", "成功"),
    ERROR(COMM_BASE + 1, "comm.error", "系统错误"),
    UNKNOWN(COMM_BASE + 2, "comm.unknown", "未知错误"),
    INTER_INNER_INVOKE_ERROR(COMM_BASE + 3, "comm.inter.inner.invoke.error", "内部系统接口调用异常"),
    INTER_OUTER_INVOKE_ERROR(COMM_BASE + 4, "comm.inter.outer.invoke.error", "外部系统接口调用异常"),
    INTER_FORBID_VISIT(COMM_BASE + 5, "comm.inter.forbid.visit", "该接口禁止访问"),
    INTER_ADDRESS_INVALID(COMM_BASE + 6, "comm.inter.address.invalid", "接口地址无效"),
    INTER_REQUEST_TIMEOUT(COMM_BASE + 7, "comm.inter.request.timeout", "接口请求超时"),
    INTER_EXCEED_LOAD(COMM_BASE + 8, "comm.inter.exceed.load", "接口负载过高"),

    /* 参数错误码 10000501 ~ 10001000 */
    PARAM_IS_INVALID(COMM_BASE + 501, "comm.param.is.invalid", "参数无效"),
    PARAM_IS_BLANK(COMM_BASE + 502, "comm.param.is.blank", "参数为空"),
    PARAM_LENGTH_OVER(COMM_BASE + 503, "comm.param.length.over", "参数长度过长"),
    INVALID_DATE_STRING(COMM_BASE + 504, "comm.param.format.error", "参数格式有误"),
    PARAM_IS_ERROR(COMM_BASE + 505, "comm.param.is.error", "参数检验错误"),

    /*用户相关错误码 10001001 ~ 10001500 */
    USER_NOT_LOGIN(COMM_BASE + 1001, "comm.user.not_login", "用户未登录"),
    USER_LOGIN_ERROR(COMM_BASE + 1002, "comm.user.login.error", "账号不存在或密码错误"),
    USER_ACCOUNT_FORBIDDEN(COMM_BASE + 1003, "comm.user.account.forbidden", "账号已被禁用"),
    USER_NOT_EXIST(COMM_BASE + 1004, "comm.user.not.exist", "用户不存在"),
    USER_EXISTED(COMM_BASE + 1005, "comm.user.already.existed", "用户已存在"),
    USER_LOGIN_TOKEN_EMPTY(COMM_BASE + 1006, "comm.user.login.token.empty", "登陆token为空"),
    USER_LOGIN_TOKEN_TIMEOUT(COMM_BASE + 1007, "comm.user.login.token.timeout", "token已过期"),
    TOKEN_ERROR(COMM_BASE + 1008, "comm.user.token.error", "该Token无效"),
    USER_NO_PERMISSION(COMM_BASE + 1009, "comm.user.no.permission", "没有访问该资源的权限"),
    USER_NO_PERMISSION_FORMAT(COMM_BASE + 1010, "comm.user.no.permission.format", "没有访问{0}资源的权限"),
    CAPTCHA_IS_INCORRECT(COMM_BASE + 1011, "comm.user.captcha.is.incorrect", "验证码错误"),
    USER_LOGIN_CREDENTIAL_TIMEOUT(COMM_BASE + 1012, "comm.user.login.credential.timeout", "证书已过期"),
    USER_LOGIN_ACCOUNT_TIMEOUT(COMM_BASE + 1013, "comm.user.login.account.timeout", "账户已过期"),
    USER_ACCOUNT_LOCKED(COMM_BASE + 1014, "comm.user.account.locked", "账号已被锁定"),

    /*返回数据相关的错误码 10002001 ~ 10002500*/
    DATA_NOT_FOUND(COMM_BASE + 2001, "comm.data.not.found", "数据不存在"),
    DATA_ALREADY_EXISTED(COMM_BASE + 2002, "comm.data.already.existed", "数据已存在"),
    DATA_IS_WRONG(COMM_BASE + 2003, "comm.data.is.wrong", "数据有误"),
    DATA_SAVE_WRONG(COMM_BASE + 2004, "comm.data.update.wrong", "数据保存出错"),
    DATA_UPDATE_WRONG(COMM_BASE + 2005, "comm.data.update.wrong", "数据更新出错"),
    DATA_DELETE_WRONG(COMM_BASE + 2006, "comm.data.delete.wrong", "数据删除出错"),
    DATA_SELECT_WRONG(COMM_BASE + 2007, "comm.data.select.wrong", "数据检索出错"),
    DATA_SERIALIZE_ERROR(COMM_BASE + 2008, "comm.data.serialize.error", "序列化失败"),
    DATA_DESERIALIZE_ERROR(COMM_BASE + 2009, "comm.data.deserialize.error", "反序列化失败"),

    /*system系统管理相关的错误码 10002501 ~ 10003500*/
    CAN_NOT_OFFLINE_YOURSELF(COMM_BASE + 2501, "system.can.not.offline.yourself", "不能踢自己下线"),
    EMAIL_EXISTED(COMM_BASE + 2502, "system.email.already.existed", "邮箱已存在"),
    MOBILE_EXISTED(COMM_BASE + 2503, "system.mobile.already.existed", "手机号已存在");

    private final Integer code;
    private final String name;
    private String message;

    CommCode(Integer code, String name, String msg) {
        this.code = code;
        this.name = name;
        this.message = msg;
    }

    @Override
    public Integer getCode() {
        return this.code;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getMessage() {
        return this.message;
    }

    public Code setMessage(String message) {
        this.message = message;
        return this;
    }

    @Override
    public String toString() {
        return String.valueOf(this.code);
    }
}
