package com.king.common.response;

import com.alibaba.fastjson.annotation.JSONField;
import com.king.common.constants.enums.Code;
import com.king.common.constants.enums.CommCode;
import lombok.Data;

import java.io.Serializable;

/**
 * 响应结果
 *
 * @author ZengL
 * @description 响应内容
 * @since 2022/11/4
 */
@Data
public class Result<T> implements Serializable {

    private static final long serialVersionUID = -1L;

    private Integer code;
    private String name;
    private String msg;
    private T body;

    public Result(Code code) {
        this.code = code.getCode();
        this.name = code.getName();
        this.msg = code.getMessage();
    }

    public Result(Code code, T body) {
        this.code = code.getCode();
        this.name = code.getName();
        this.msg = code.getMessage();
        this.body = body;
    }

    public Result(Integer code, String name, String msg) {
        this.code = code;
        this.name = name;
        this.msg = msg;
    }

    public static <T> Result<T> success() {
        return new Result<>(CommCode.SUCCESS);
    }

    public static <T> Result<T> fail() {
        return new Result<>(CommCode.ERROR);
    }

    public static <T> Result<T> build(Code code) {
        return new Result<>(code);
    }

    public static <T> Result<T> build(T body) {
        return new Result<>(CommCode.SUCCESS, body);
    }

    public static <T> Result<T> build(Code code, T body) {
        return new Result<>(code, body);
    }

    public static <T> Result<T> build(Integer code, String name, String message) {
        return new Result<>(code, name, message);
    }

    @JSONField(serialize = false)
    public boolean isSuccess() {
        return CommCode.SUCCESS.getCode().equals(this.getCode());
    }

}
