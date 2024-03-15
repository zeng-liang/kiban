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
 * @description: 角色资源DTO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("角色资源DTO")
public class RoleAuthorityDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("用户id")
    private Long roleId;

    @ApiModelProperty("资源id")
    private Long authorityId;

}
