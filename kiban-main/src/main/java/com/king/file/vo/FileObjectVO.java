package com.king.file.vo;

import com.king.common.model.BaseVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件对象前端返回VO
 *
 * @author ZengL
 * @description 文件对象前端返回VO
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("文件对象VO")
public class FileObjectVO extends BaseVO {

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
