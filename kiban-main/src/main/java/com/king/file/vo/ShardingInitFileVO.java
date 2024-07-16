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
public class ShardingInitFileVO {

    @ApiModelProperty("开始上传的分片索引")
    private Integer chunk;

    @ApiModelProperty("文件上传漂移量")
    private Long offset;

    @ApiModelProperty("传输信息 1秒传、2断点续传、3开始上传 4传输完成")
    private Integer uploadMessage;

}
