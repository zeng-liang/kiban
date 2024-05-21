package com.king.file.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author ZengL
 * @description 批量下载参数
 * @since 2024/5/21
 */
@Data
@ApiModel("批量下载参数DTO")
public class MulFileDownloadDTO {

    @ApiModelProperty("文件详细")
    private List<FileInfoDTO> fileDownload;

    @ApiModelProperty("压缩包名称")
    private String zipFileName;
}
