package com.king.file.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.king.common.model.MybatisBaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 文件分片实体类
 *
 * @author ZengL
 * @description 文件分片实体类
 * @since 2024-05-28
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)

@TableName("t_file_sharding")
@ApiModel("文件分片实体类")
public class FileSharding extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("分片索引")
    @TableField("chunk")
    private Integer chunk;

    @ApiModelProperty("分片总数")
    @TableField("chunks")
    private Integer chunks;

    @ApiModelProperty("从哪个坐标开始写入")
    @TableField("position")
    private Long position;

    @ApiModelProperty("分片MD5")
    @TableField("file_md5")
    private String fileMd5;

    @ApiModelProperty("文件特征md5，总MD5")
    @TableField("feature_md5")
    private String featureMd5;

    @ApiModelProperty("分片存储路径")
    @TableField("filePath")
    private String filePath;

    @ApiModelProperty("当前分片大小")
    @TableField("size")
    private Long size;

    @ApiModelProperty("文件存储类型 1本地 2minio")
    @TableField("storageType")
    private Integer storageType;

    public FileSharding() {

    }

    public FileSharding(Integer chunk, Integer chunks, Long position, String fileMd5, String featureMd5, String filePath, Long size, Integer storageType) {
        this.chunk = chunk;
        this.chunks = chunks;
        this.position = position;
        this.fileMd5 = fileMd5;
        this.featureMd5 = featureMd5;
        this.filePath = filePath;
        this.size = size;
        this.storageType = storageType;
    }
}
