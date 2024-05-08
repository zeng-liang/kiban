package com.king.minio.dto;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @description minio分页参数
 * @since 2022/12/30
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("minio分页页查询条件")
public class MinioObjectPageCondition extends BasePageCondition {
    private static final long serialVersionUID = 8197595988745537971L;
    @ApiModelProperty("桶名称")
    private String bucketName;
    @ApiModelProperty("对象名称")
    private String objectName;
    @ApiModelProperty("大小")
    private Long size;
}
