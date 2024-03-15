package com.king.system.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import java.util.List;

/**
 * 前端传输的实体
 *
 * @author ZengL
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户添加DTO")
public class UserRegisterDTO {

    @Valid
    @ApiModelProperty(value = "用户信息", required = true)
    private UserDTO userDTO;
    @ApiModelProperty(value = "角色信息")
    private List<RoleDTO> roleDTOS;
    @ApiModelProperty(value = "用户组信息")
    private List<GroupDTO> groupDTOS;

}