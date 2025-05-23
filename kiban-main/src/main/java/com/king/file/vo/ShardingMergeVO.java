package com.king.file.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author ZengL
 * @description
 * @since 2024/5/30
 */
@Data
@ApiModel("文件分片合并VO")
public class ShardingMergeVO {

    @ApiModelProperty("总文件md5")
    private String featureMd5;

    @ApiModelProperty("传输结果 成功 失败")
    private Boolean mergeResult;

    @ApiModelProperty("传输进度 进度百分比")
    private Integer uploadProcess;
    
}
