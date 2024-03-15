package com.king.poc.dto;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @since: 2022/12/30
 * @description:
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("POC分页页查询条件")
public class PocPageCondition extends BasePageCondition {

    private static final long serialVersionUID = 267574488289261285L;
    @ApiModelProperty("编号")
    private String code;
    @ApiModelProperty("名称")
    private String name;
}
