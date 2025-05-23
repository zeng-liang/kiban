package com.king.system.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ZengL
 * @description 验证码VO
 * @since 2023/12/8
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("验证码VO")
public class CaptchaVO {

    @ApiModelProperty("唯一识别码key")
    private String userKey;

    @ApiModelProperty("验证码")
    private String code;

    @ApiModelProperty("验证码图片Base64加密")
    private String captchaImg;
}
