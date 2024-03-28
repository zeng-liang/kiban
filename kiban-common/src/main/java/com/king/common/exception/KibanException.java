package com.king.common.exception;

import com.king.common.constants.enums.CommCode;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @since: 2024/1/3
 * @description: 自定义异常
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class KibanException extends RuntimeException {

    private static final long serialVersionUID = -5055560674849228797L;
    /**
     * 错误码
     */
    protected int errorCode;
    /**
     * 错误名称
     */
    protected String errorName;
    /**
     * 错误信息
     */
    protected String errorMsg;

    public KibanException() {
        super();
    }

    public KibanException(CommCode commCode) {
        super(commCode.getCode().toString());
        this.errorCode = commCode.getCode();
        this.errorName = commCode.getName();
        this.errorMsg = commCode.getMessage();
    }

    public KibanException(CommCode commCode, Throwable cause) {
        super(commCode.getCode().toString());
        this.errorCode = commCode.getCode();
        this.errorName = commCode.getName();
        this.errorMsg = commCode.getMessage();
    }

    public KibanException(String errorMsg) {
        super(errorMsg);
        this.errorMsg = errorMsg;
    }

    public KibanException(Integer errorCode, String errorMsg) {
        super(errorCode.toString());
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }

    public KibanException(Integer errorCode, String errorName, String errorMsg) {
        super(errorCode.toString());
        this.errorCode = errorCode;
        this.errorName = errorName;
        this.errorMsg = errorMsg;
    }

    public KibanException(Integer errorCode, String errorName, String errorMsg, Throwable cause) {
        super(errorCode.toString(), cause);
        this.errorCode = errorCode;
        this.errorName = errorName;
        this.errorMsg = errorMsg;
    }

    @Override
    public Throwable fillInStackTrace() {
        return this;
    }
}
