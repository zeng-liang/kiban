package com.king.dictionary.vo;

import com.king.common.model.BaseVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据字典数据项表前端返回VO
 *
 * @author ZengL
 * @description 数据字典数据项表前端返回VO
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("数据字典数据项表VO")
public class DictionaryItemVO extends BaseVO {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("所属节点t_dictionary_type主键")
    private Long type;

    @ApiModelProperty("节点编码,同类型下唯一,不可编辑")
    private String code;

    @ApiModelProperty("数据项名称")
    private String name;

    @ApiModelProperty("排序")
    private Integer sequence;
}
