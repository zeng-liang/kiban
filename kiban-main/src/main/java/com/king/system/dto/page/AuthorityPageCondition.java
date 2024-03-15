package com.king.system.dto.page;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 资源权限分页查询条件
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("资源权限分页查询条件")
public class AuthorityPageCondition extends BasePageCondition {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("资源名称")
    private String authorityName;

    @ApiModelProperty("资源权限类型")
    private String authorityType;

    @ApiModelProperty("http请求方式")
    private String httpMethod;

    @ApiModelProperty("资源 对于菜单：表示路由")
    private String url;

    @ApiModelProperty("菜单图标（只有type是MENU、PAGE、BUTTON时适用）")
    private String icon;

}
