package com.king.file.dto.page;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件对象关系分页参数
 *
 * @author ZengL
 * @description 文件对象关系分页参数
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("文件对象关系分页查询条件")
public class FileIndexPageCondition extends BasePageCondition {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("引用的表名称")
    private String tableName;

    @ApiModelProperty("引用的表id")
    private Long tableId;

    @ApiModelProperty("对应的文件id")
    private Long fileId;
}
