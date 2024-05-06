package com.king.system.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author: ZengL
 * @since: 2024/4/9
 * @description: 用户信息vo
 */
@Data
public class UserInfoVO {
    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("用户账户")
    private String account;

    @ApiModelProperty("用户名称")
    private String userName;

    @ApiModelProperty("角色")
    private List<String> roles;

    @ApiModelProperty("菜单")
    private List<String> menus;

    @ApiModelProperty("用户头像")
    private String avatar;
}
