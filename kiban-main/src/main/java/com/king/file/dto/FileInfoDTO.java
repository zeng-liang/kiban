package com.king.file.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ZengL
 * @description 批量下载参数
 * @since 2024/5/21
 */
@Data
@ApiModel("文件参数DTO")
public class FileInfoDTO {

    @ApiModelProperty("文件id")
    private Long id;

    @ApiModelProperty("文件路径")
    private String filePath;

    @ApiModelProperty("文件名称")
    private String fileName;
}
