package com.king.system.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: ZengL
 * @description 系统信息VO
 * @since 2024/2/29
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("系统信息VO")
public class SysInfoVO {

    @ApiModelProperty("是否展示验证码")
    private Boolean showCaptcha;

    @ApiModelProperty("系统名称")
    private String systemName = "dadad ";
}
