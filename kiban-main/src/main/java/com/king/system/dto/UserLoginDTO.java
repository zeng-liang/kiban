package com.king.system.dto;

import com.king.common.constants.RegexConstant;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * @author ZengL
 * @date 2019-04-02 17:26:16
 */
@Data
@ApiModel("用户登录对象")
public class UserLoginDTO {
    @ApiModelProperty(value = "账号", required = true)
    @NotBlank(message = "账号不能为空")
    @Pattern(regexp = RegexConstant.REGEX_USERNAME, message = "用户名格式有误")
    private String account;

    @ApiModelProperty(value = "密码", required = true)
    @NotBlank(message = "密码不能为空")
    private String password;

    @ApiModelProperty(value = "验证码")
    private String userKey;

    @ApiModelProperty(value = "验证码")
    private String code;

}