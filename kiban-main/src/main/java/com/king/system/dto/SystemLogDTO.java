package com.king.system.dto;

import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 系统日志DTO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("系统日志DTO")
public class SystemLogDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("接口名称")
    private String name;

    @ApiModelProperty("接口地址")
    private String url;

    @ApiModelProperty("访问人IP")
    private String ip;

    @ApiModelProperty("访问人ID")
    private Long userId;

    @ApiModelProperty("访问人姓名")
    private String userName;

    @ApiModelProperty("状态")
    private Integer status;

    @ApiModelProperty("接口执行时间")
    private Long executeTime;
}
