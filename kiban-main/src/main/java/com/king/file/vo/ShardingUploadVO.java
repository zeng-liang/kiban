package com.king.file.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ZengL
 * @description
 * @since 2024/5/27
 */
@Data
@ApiModel("文件分片上传VO")
public class ShardingUploadVO {

    @ApiModelProperty("当前分片索引")
    private Integer chunk;

    @ApiModelProperty("总分片数")
    private Integer chunks;

    @ApiModelProperty("分片md5")
    private String fileMd5;

    @ApiModelProperty("总文件md5")
    private String featureMd5;

    @ApiModelProperty("传输结果 成功 失败")
    private Boolean uploadResult;

    @ApiModelProperty("传输信息 1秒传、2断点续传、3分片上传 4传输完成")
    private Integer uploadMessage;

    @ApiModelProperty("传输进度 进度百分比")
    private Integer uploadProcess;
}
