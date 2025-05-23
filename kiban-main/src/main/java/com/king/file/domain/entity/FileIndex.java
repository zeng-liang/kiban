package com.king.file.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.king.common.model.MybatisBaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 文件对象实体类
 *
 * @author ZengL
 * @description 文件对象实体类
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@TableName("t_file_index")
@ApiModel("文件对象关系实体类")
public class FileIndex extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;

    @ApiModelProperty("引用的表名称")
    @TableField("table_name")
    private String tableName;

    @ApiModelProperty("引用的表id")
    @TableField("table_id")
    private Long tableId;

    @ApiModelProperty("对应的文件id")
    @TableField("file_id")
    private Long fileId;
}
