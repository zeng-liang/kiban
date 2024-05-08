package com.king.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.king.common.model.MybatisBaseEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 权限表
 *
 * @author ZengL
 * @since 2022-04-14
 * id 1-999 菜单
 * id 1000-9999 页面
 * id 10000-99999 按钮
 * id 100000 之后是接口
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_authority")
public class Authority extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("父节点")
    @TableField("parent")
    private Long parent;

    @ApiModelProperty("资源名称")
    @TableField("name")
    private String name;

    @ApiModelProperty(value = "资源类型MENU、PAGE、BUTTON INTERFACE", notes = "MENU菜单，PAGE具体页面，BUTTON按钮，INTERFACE接口")
    @TableField("type")
    private String type;

    @ApiModelProperty("请求方式")
    @TableField("http_method")
    private String httpMethod;

    @ApiModelProperty("url链接")
    @TableField("url")
    private String url;

    @ApiModelProperty("图标链接")
    @TableField("icon")
    private String icon;

    @ApiModelProperty("排序")
    @TableField("sequence")
    private Integer sequence;

    @ApiModelProperty("描述")
    @TableField("description")
    private String description;

}
