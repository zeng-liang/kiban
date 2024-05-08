package com.king.poc.vo;

import com.king.common.model.BaseVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @description PocVO
 * @since 2022/11/4
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PocVO extends BaseVO {

    private static final long serialVersionUID = -1;
    @ApiModelProperty("号码")
    private String code;

    @ApiModelProperty("名称")
    private String name;
}
