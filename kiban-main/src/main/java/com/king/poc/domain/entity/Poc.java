package com.king.poc.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.king.common.model.MybatisBaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author ZengL
 * @description poc实体
 * @since 2022/11/4
 */
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("t_poc")
public class Poc extends MybatisBaseEntity {

    private static final long serialVersionUID = -4496360019776387037L;
    @TableField("code")
    @JsonProperty("code")
    private String code;

    @TableField("name")
    @JsonProperty("name")
    private String name;

}
