package com.king.system.vo;

import com.king.common.model.BaseVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 角色资源VO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("角色资源VO")
public class RoleAuthorityVO extends BaseVO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("用户id")
    private Long roleId;

    @ApiModelProperty("资源id")
    private Long authorityId;

}
