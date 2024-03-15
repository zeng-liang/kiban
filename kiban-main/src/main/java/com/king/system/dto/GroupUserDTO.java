package com.king.system.dto;

import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户组用户DTO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户组用户DTO")
public class GroupUserDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("角色id")
    private Long groupId;

}
