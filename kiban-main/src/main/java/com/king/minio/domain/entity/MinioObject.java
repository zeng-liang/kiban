package com.king.minio.domain.entity;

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
 * @since: 2022/12/30
 * @description: Minio对象
 */
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("t_minio_object")
public class MinioObject extends MybatisBaseEntity {
    private static final long serialVersionUID = -7150493765710940116L;
    /**
     * 桶名称
     */
    @TableField("bucket")
    @JsonProperty("bucket")
    private String bucket;
    /**
     * 对象名称
     */
    @TableField("object")
    @JsonProperty("object")
    private String object;
    /**
     * 文件md5
     */
    @TableField("file_md5")
    @JsonProperty("fileMd5")
    private String fileMd5;
    /**
     * 文件名称
     */
    @TableField("file_name")
    @JsonProperty("fileName")
    private String fileName;
    /**
     * 大小
     */
    @TableField("size")
    @JsonProperty("size")
    private Long size;
}
