package com.king.dictionary.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.king.common.model.MybatisBaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 数据字典数据项表实体类
 *
 * @author ZengL
 * @description 数据字典数据项表实体类
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@TableName("t_dictionary_item")
@ApiModel("数据字典数据项表实体类")
public class DictionaryItem extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("父节点")
    @TableField("parent")
    private Long parent;

    @ApiModelProperty("所属节点t_dictionary_type主键")
    @TableField("type")
    private Long type;

    @ApiModelProperty("节点编码,同类型下唯一,不可编辑")
    @TableField("code")
    private String code;

    @ApiModelProperty("数据项名称")
    @TableField("name")
    private String name;

    @ApiModelProperty("排序")
    @TableField("sequence")
    private Integer sequence;
}
