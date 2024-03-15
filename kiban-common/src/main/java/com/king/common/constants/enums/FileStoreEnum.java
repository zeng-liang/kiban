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
public enum FileStoreEnum {
    /**
     * 本地存储
     */
    FILE_LOCAL_STORE_TYPE("0", "本地存储"),
    /**
     * minio存储
     */
    FILE_MINIO_STORE_TYPE("1", "minio存储");

    @Getter
    @Setter
    @EnumValue
    private String value;

    @Getter
    @Setter
    @JsonValue
    private String label;

}
