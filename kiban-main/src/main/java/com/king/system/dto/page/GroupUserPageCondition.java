package com.king.system.dto.page;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户组用户
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("用户组用户分页查询条件")
public class GroupUserPageCondition extends BasePageCondition {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("用户组id")
    private Long groupId;

}
