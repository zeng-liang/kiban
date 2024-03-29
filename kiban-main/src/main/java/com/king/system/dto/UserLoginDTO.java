package com.king.system.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author ZengL
 * @date 2019-04-02 17:26:16
 */
@Data
@ApiModel("用户登录对象")
public class UserLoginDTO {
    @ApiModelProperty(value = "账号，邮箱，手机号", required = true)
    @NotBlank(message = "账号，邮箱，手机号不能为空")
    private String account;

    @ApiModelProperty(value = "密码", required = true)
    @NotBlank(message = "密码不能为空")
    private String password;

    @ApiModelProperty(value = "登陆类型 1账号密码 2邮箱密码 3手机号密码 4邮箱验证码 5手机号验证码", required = true)
    @NotNull(message = "登陆类型不能为空")
    private Integer loginType;

    @ApiModelProperty(value = "验证码key")
    private String userKey;

    @ApiModelProperty(value = "验证码")
    private String code;

}