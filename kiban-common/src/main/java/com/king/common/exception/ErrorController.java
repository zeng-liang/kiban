package com.king.common.exception;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @author ZengL
 */
@Api(tags = "内部错误页面")
@RestController
public class ErrorController {

    @ApiOperation("内部错误-异常抛出")
    @RequestMapping("error/throw")
    public void rethrow(HttpServletRequest request) throws Exception {
        Exception attribute = (Exception) request.getAttribute("filter.error");
        Throwable cause = attribute.getCause();
        if (cause instanceof KibanException) {
            throw new KibanException(((KibanException) cause).getErrorCode(), ((KibanException) cause).getErrorName(), ((KibanException) cause).getErrorMsg());
        }
        if (cause instanceof NullPointerException) {
            throw new NullPointerException();
        } else {
            throw new Exception();
        }
    }
}
