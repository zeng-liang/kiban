package com.king.dictionary.dto.page;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据字典节点信息表分页参数
 *
 * @author ZengL
 * @description 数据字典节点信息表分页参数
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("数据字典节点信息表分页查询条件")
public class DictionaryTypePageCondition extends BasePageCondition {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("节点编码,全局编码唯一,不可编辑")
    private String code;

    @ApiModelProperty("数据节点名称")
    private String name;
}
