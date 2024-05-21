package com.king.file.vo;

import com.king.common.model.BaseVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件对象关系前端返回VO
 *
 * @author ZengL
 * @description 文件对象关系前端返回VO
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("文件对象关系VO")
public class FileIndexVO extends BaseVO {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("引用的表名称")
    private String tableName;

    @ApiModelProperty("引用的表id")
    private Long tableId;

    @ApiModelProperty("对应的文件id")
    private Long fileId;
}
