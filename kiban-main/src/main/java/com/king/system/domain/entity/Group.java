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
 * 用户组表
 *
 * @author ZengL
 * @since 2020-04-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_group")
public class Group extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("父组")
    @TableField("parent")
    private Long parent;

    @ApiModelProperty("组名称")
    @TableField("name")
    private String name;

    @ApiModelProperty("组编码")
    @TableField("code")
    private String code;

}
