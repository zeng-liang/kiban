package com.king.system.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 返回给前端的实体类
 *
 * @author ZengL
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户添加VO")
public class UserRegisterVO {

    @ApiModelProperty("用户信息")
    private UserVO userVO;

    @ApiModelProperty("角色信息")
    private List<RoleVO> roleVOList;

    @ApiModelProperty("用户组信息")
    private List<GroupVO> groupVOList;

}