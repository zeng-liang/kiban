package com.king.file.dto;

import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件对象前端传入DTO
 *
 * @author ZengL
 * @description 文件对象前端传入DTO
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("文件对象DTO")
public class FileObjectDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("文件md5")
    private String fileMd5;

    @ApiModelProperty("文件特征md5")
    private String featureMd5;

    @ApiModelProperty("文件存储路径")
    private String filePath;

    @ApiModelProperty("文件存储名称")
    private String fileName;

    @ApiModelProperty("文件大小")
    private Long size;

    @ApiModelProperty("文件存储类型 1本地 2minio")
    private Integer storageType;
}
