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
 **/
@AllArgsConstructor
public enum SortEnum {
    /**
     * 升序
     */
    ASC("ASC", "升序"),
    /**
     * 降序
     */
    DESC("DESC", "降序");

    @Getter
    @Setter
    @EnumValue
    private String value;

    @Getter
    @Setter
    @JsonValue
    private String label;

}
