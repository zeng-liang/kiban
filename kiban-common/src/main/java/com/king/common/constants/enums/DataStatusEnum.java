package com.king.common.constants.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 排序枚举
 *
 * @author ZengL
 * 数据库删除数据状态
 * 0未删除
 * 1逻辑删除
 * 2物理删除（虚拟）
 **/
@AllArgsConstructor
public enum DataStatusEnum {
    /**
     * 未删除
     */
    NO_DELETE_FLAG(0, "未删除"),
    /**
     * 逻辑删除
     */
    LOGIC_DELETE_FLAG(1, "逻辑删除"),
    /**
     * 物理删除（虚拟）
     */
    PHYSICS_DELETE_FLAG(2, "物理删除（虚拟）");

    @Getter
    @Setter
    @EnumValue
    private Integer value;

    @Getter
    @Setter
    @JsonValue
    private String label;

}
