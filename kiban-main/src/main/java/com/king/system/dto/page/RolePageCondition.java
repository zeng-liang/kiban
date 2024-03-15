package com.king.system.dto.page;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 角色分页查询条件
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("角色分页查询条件")
public class RolePageCondition extends BasePageCondition {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("角色名称")
    private String roleName;

}
