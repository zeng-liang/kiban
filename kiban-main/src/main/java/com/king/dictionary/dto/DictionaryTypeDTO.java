package com.king.dictionary.dto;

import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据字典节点信息表前端传入DTO
 *
 * @author ZengL
 * @description 数据字典节点信息表前端传入DTO
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("数据字典节点信息表DTO")
public class DictionaryTypeDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("节点编码,全局编码唯一,不可编辑")
    private String code;

    @ApiModelProperty("数据节点名称")
    private String name;
}
