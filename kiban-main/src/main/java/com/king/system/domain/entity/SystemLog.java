package com.king.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.king.common.model.MybatisBaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 系统管理日志表
 *
 * @author ZengL
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("系统日志表")
@TableName("t_sys_log")
public class SystemLog extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("接口名称")
    @TableField("name")
    private String name;

    @ApiModelProperty("接口地址")
    @TableField("url")
    private String url;

    @ApiModelProperty("访问人IP")
    @TableField("ip")
    private String ip;

    @ApiModelProperty("访问人ID")
    @TableField("user_id")
    private Long userId;

    @ApiModelProperty("状态")
    @TableField("status")
    private Integer status;

    @ApiModelProperty("接口执行时间")
    @TableField("execute_time")
    private Long executeTime;

}
