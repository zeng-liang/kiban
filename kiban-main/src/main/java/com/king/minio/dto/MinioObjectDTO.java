package com.king.minio.dto;

import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MinioObjectDTO extends BaseDTO {

    @ApiModelProperty("桶名称")
    private String bucketName;
    @ApiModelProperty("对象名称")
    private String objectName;
    @ApiModelProperty("大小")
    private Long size;
    @ApiModelProperty("文件MD5")
    private String fileMd5;
    @ApiModelProperty("文件名称")
    private String fileName;
}

