package com.king.system.dto.page;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @description 系统日志分页查询条件
 * @since 2023/11/1
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("系统日志分页查询条件")
public class SystemLogPageCondition extends BasePageCondition {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("接口名称")
    private String name;

    @ApiModelProperty("接口地址")
    private String url;

    @ApiModelProperty("访问人IP")
    private String ip;

    @ApiModelProperty("访问人ID")
    private Integer userId;

    @ApiModelProperty("状态")
    private Integer status;
}
