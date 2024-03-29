package com.king.system.vo;

import com.king.common.model.BaseVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户组VO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户组VO")
public class GroupVO extends BaseVO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("父组id")
    private Long parent;

    @ApiModelProperty("用户组名称")
    private String name;

    @ApiModelProperty("用户组代码")
    private String code;

}
