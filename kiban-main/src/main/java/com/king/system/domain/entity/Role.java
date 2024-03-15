package com.king.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.king.common.model.MybatisBaseEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 角色表
 *
 * @author ZengL
 * @since 2020-04-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_role")
public class Role extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("排序")
    @TableField("name")
    private String name;

    @ApiModelProperty("类型")
    @TableField("type")
    private String type;

    @ApiModelProperty("描述")
    @TableField("description")
    private String description;

}
