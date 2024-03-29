package com.king.common.exception;

import com.king.common.constants.enums.CommCode;
import com.king.common.response.Result;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ZengL
 * @description: 自定义异常处理
 */
@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理自定义的业务异常
     *
     * @param e 异常
     * @return 结果
     */
    @ExceptionHandler(value = KibanException.class)
    @ResponseBody
    @ApiOperation("自定义异常-业务异常")
    public Result<Object> kibanExceptionHandler(KibanException e) {
        log.error("发生业务异常！原因是:", e);
        return Result.build(e.getErrorCode(), e.getErrorName(), e.getErrorMsg());
    }

    /**
     * 处理空指针的异常
     *
     * @param e 异常
     * @return 结果
     */
    @ExceptionHandler(value = NullPointerException.class)
    @ResponseBody
    @ApiOperation("自定义异常-空指针异常")
    public Result<Object> exceptionHandler(NullPointerException e) {
        log.error("发生空指针异常！原因是:", e);
        return Result.build(CommCode.ERROR);
    }

    /**
     * 校验的异常
     * MethodArgumentNotValidException 处理请求参数格式错误 @RequestBody上使用@Valid 实体上使用@NotNull等，验证失败后抛出的异常是MethodArgumentNotValidException异常
     *
     * @param e 异常
     * @return 结果
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    @ApiOperation("自定义异常-参数校验异常")
    public Result<Object> exceptionHandler(MethodArgumentNotValidException e) {
        log.error("发生MethodArgumentNotValidException校验异常！原因是:", e);
        BindingResult bindingResult = e.getBindingResult();
        return this.getBindError(bindingResult);
    }

    /**
     * 校验的异常
     * BindException 处理Get请求中 使用@Valid 验证路径中请求实体校验失败后抛出的异常
     *
     * @param e 异常
     * @return 结果
     */
    @ExceptionHandler(BindException.class)
    @ResponseBody
    @ApiOperation("自定义异常-Bind校验异常")
    public Result<Object> bindExceptionHandler(BindException e) {
        log.error("发生BindException校验异常！原因是:", e);
        BindingResult bindingResult = e.getBindingResult();
        return this.getBindError(bindingResult);
    }

    /**
     * 校验的异常
     * ConstraintViolationException 处理请求参数格式错误 @RequestParam上validate失败后抛出的异常是ConstraintViolationException
     *
     * @param e 异常
     * @return 结果
     */
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseBody
    @ApiOperation("自定义异常-格式错误校验异常")
    public Result<Object> constraintViolationExceptionHandler(ConstraintViolationException e) {
        String message = e.getConstraintViolations().stream().map(ConstraintViolation::getMessage).collect(Collectors.joining());
        log.error("发生ConstraintViolationException校验异常！原因是:", e);
        if (StringUtils.isNotBlank(message)) {
            return Result.build(CommCode.PARAM_IS_ERROR.getCode(), CommCode.PARAM_IS_ERROR.getName(), message);
        }
        return Result.build(CommCode.PARAM_IS_ERROR);
    }


    /**
     * 处理其他异常
     *
     * @param e 异常
     * @return 结果
     */
    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    @ApiOperation("自定义异常-未知异常")
    public Result<Object> exceptionHandler(Exception e) {
        log.error("发生未知异常！原因是:", e);
        return Result.build(CommCode.UNKNOWN);
    }

    /**
     * 获取异常内容
     *
     * @param bindingResult bindingResult
     * @return 异常
     */
    @NotNull
    private Result<Object> getBindError(BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            List<ObjectError> allErrors = bindingResult.getAllErrors();
            if (!allErrors.isEmpty()) {
                FieldError fieldError = (FieldError) allErrors.get(0);
                return Result.build(CommCode.PARAM_IS_ERROR.getCode(), CommCode.PARAM_IS_ERROR.getName(), fieldError.getDefaultMessage());
            }
        }
        return Result.build(CommCode.PARAM_IS_ERROR);
    }
}
