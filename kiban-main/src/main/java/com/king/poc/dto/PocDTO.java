package com.king.poc.dto;

import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @description PocDTO
 * @since 2022/11/4
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PocDTO extends BaseDTO {

    private static final long serialVersionUID = -1;
    @ApiModelProperty("号码")
    private String code;

    @ApiModelProperty("名称")
    private String name;
}
