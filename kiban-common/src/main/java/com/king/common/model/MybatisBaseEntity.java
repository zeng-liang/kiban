package com.king.common.model;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.data.domain.Persistable;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Transient;
import java.io.Serializable;
import java.util.Date;

/**
 * @author ZengL
 * @since: 2022/7/5
 * @description: 实体类的父类，存放了必须的几个校验字段
 */
@Data
public abstract class MybatisBaseEntity implements Serializable {
    private static final long serialVersionUID = -1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 创建者ID
     */
    @TableField(value = "create_user", fill = FieldFill.INSERT)
    private Long createUser;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 更新者ID
     */
    @TableField(value = "update_user", fill = FieldFill.INSERT_UPDATE)
    private Long updateUser;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    /**
     * 是否删除 0 未删除 1已删除
     */
    @TableField("del_flag")
    private Integer delFlag = 0;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    @Transient
    @JsonIgnore
    public boolean isNew() {
        return null == this.getId();
    }

    @Override
    public boolean equals(final Object obj) {
        if (null == obj) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!this.getClass().equals(obj.getClass())) {
            return false;
        }
        final Persistable<?> that = (Persistable<?>) obj;
        return null != this.getId() && this.getId().equals(that.getId());
    }

    /** mysql建表语句
     CREATE TABLE `newTable` (
     `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
     `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
     `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
     `create_user` bigint DEFAULT NULL COMMENT '创建人',
     `update_user` bigint DEFAULT NULL COMMENT '更新人',
     `del_flag` int DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
     `remark` varchar(255) DEFAULT NULL COMMENT '备注',
     PRIMARY KEY (`id`) USING BTREE
     ) ENGINE=InnoDB COMMENT = 'newTable';
     **/
}
