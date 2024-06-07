package com.king.file.dto;

import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件分片前端传入DTO
 *
 * @author ZengL
 * @description 文件分片前端传入DTO
 * @since 2024-05-28
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("文件分片DTO")
public class FileShardingDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("分片索引")
    private Integer index;

    @ApiModelProperty("分片总数")
    private Integer total;

    @ApiModelProperty("从哪个坐标开始写入")
    private Long start;

    @ApiModelProperty("分片MD5")
    private String fileMd5;

    @ApiModelProperty("文件特征md5，总MD5")
    private String featureMd5;

    @ApiModelProperty("分片存储路径")
    private String filePath;

    @ApiModelProperty("当前分片大小")
    private Long size;

    @ApiModelProperty("文件存储类型 1本地 2minio")
    private Integer storageType;
}
