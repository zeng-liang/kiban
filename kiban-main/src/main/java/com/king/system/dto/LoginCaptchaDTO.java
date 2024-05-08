package com.king.system.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author: ZengL
 * @description 登陆验证码dto
 * @since 2024/3/29
 */
@Data
@ApiModel("登陆验证码对象")
public class LoginCaptchaDTO {

    @ApiModelProperty(value = "账号，邮箱，手机号", required = true)
    @NotBlank(message = "账号，邮箱，手机号不能为空")
    private String account;

    @ApiModelProperty(value = "登陆类型", required = true)
    @NotNull(message = "登陆类型不能为空")
    private Integer loginType;
}
