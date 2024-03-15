package com.king.system.dto;

import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户组DTO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户组DTO")
public class GroupDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("父组id")
    private Long parent;

    @ApiModelProperty(value = "用户组名称", required = true)
    @NotBlank(message = "用户组名称不能为空")
    @Length(min = 1, max = 20, message = "用户组名称长度不合法")
    private String name;

    @ApiModelProperty(value = "用户组代码", required = true)
    @NotBlank(message = "用户组代码不能为空")
    @Length(min = 1, max = 20, message = "用户组代码长度不合法")
    private String code;

}
