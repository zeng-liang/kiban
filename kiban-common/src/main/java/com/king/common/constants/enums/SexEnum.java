package com.king.common.constants.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.baomidou.mybatisplus.annotation.IEnum;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 性别枚举类
 *
 * @author ZengL
 **/
@AllArgsConstructor
public enum SexEnum implements IEnum<String> {
    /**
     * 男
     */
    M("M", "男"),
    /**
     * 女
     */
    F("F", "女");

    @Getter
    @Setter
    @EnumValue
    private String value;

    @Getter
    @Setter
    @JsonValue
    private String label;

    /**
     * 获取枚举labels
     *
     * @return labels
     */
    public static String[] getLabels() {
        String[] labels = new String[2];
        SexEnum[] values = SexEnum.values();
        for (int i = 0; i < values.length; i++) {
            labels[i] = values[i].getLabel();
        }
        return labels;
    }

    /**
     * 根据label获取枚举
     *
     * @param label SexEnum
     * @return SexEnum
     */
    public static SexEnum getByLabel(String label) {
        SexEnum[] values = SexEnum.values();
        for (SexEnum sexEnum : values) {
            if (sexEnum.getLabel().equals(label)) {
                return sexEnum;
            }
        }
        return null;
    }
}