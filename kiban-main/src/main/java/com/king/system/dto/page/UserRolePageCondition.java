package com.king.system.dto.page;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户角色
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("用户角色分页查询条件")
public class UserRolePageCondition extends BasePageCondition {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("角色id")
    private Long roleId;

}
