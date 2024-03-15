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
 * 用户组用户关系表
 *
 * @author ZengL
 * @since 2020-04-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_group_user")
public class GroupUser extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("组id")
    @TableField("group_id")
    private Long groupId;

    @ApiModelProperty("人员id")
    @TableField("user_id")
    private Long userId;

}
