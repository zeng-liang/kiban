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
 * @description: 角色DTO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("角色DTO")
public class RoleDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty(value = "角色名称", required = true)
    @NotBlank(message = "角色名称不能为空")
    @Length(min = 1, max = 20, message = "角色名称长度不合法")
    private String name;

    @ApiModelProperty("角色类型")
    private String type;

    @ApiModelProperty("角色描述")
    private String description;

}
