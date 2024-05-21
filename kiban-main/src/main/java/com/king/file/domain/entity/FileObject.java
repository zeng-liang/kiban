package com.king.file.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.king.common.model.MybatisBaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 文件对象实体类
 *
 * @author ZengL
 * @description 文件对象实体类
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@TableName("t_file_object")
@ApiModel("文件对象实体类")
public class FileObject extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("文件md5")
    @TableField("file_md5")
    private String fileMd5;

    @ApiModelProperty("文件特征md5")
    @TableField("feature_md5")
    private String featureMd5;

    @ApiModelProperty("文件存储路径")
    @TableField("file_path")
    private String filePath;

    @ApiModelProperty("文件存储名称")
    @TableField("file_name")
    private String fileName;

    @ApiModelProperty("文件大小")
    @TableField("size")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long size;

    @ApiModelProperty("文件存储类型 1本地 2minio")
    @TableField("storage_type")
    private Integer storageType;
}
