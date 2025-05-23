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
 * 数据字典节点信息表实体类
 *
 * @author ZengL
 * @description 数据字典节点信息表实体类
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@TableName("t_dictionary_type")
@ApiModel("数据字典节点信息表实体类")
public class DictionaryType extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("父节点")
    @TableField("parent")
    private Long parent;

    @ApiModelProperty("节点编码,全局编码唯一,不可编辑")
    @TableField("code")
    private String code;

    @ApiModelProperty("数据节点名称")
    @TableField("name")
    private String name;
}
