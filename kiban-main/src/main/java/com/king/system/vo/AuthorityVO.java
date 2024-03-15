package com.king.system.vo;

import com.king.common.model.BaseVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.http.HttpMethod;

import javax.validation.constraints.NotBlank;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 资源VO
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("资源VO")
public class AuthorityVO extends BaseVO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("父级资源")
    private Long parent;

    @NotBlank(message = "资源名称不能为空")
    @Length(min = 1, max = 32, message = "资源名称长度不合法")
    @ApiModelProperty(value = "资源名称", required = true)
    private String name;

    @ApiModelProperty(value = "资源类型MENU、PAGE、BUTTON", notes = "MENU表示菜单，PAGE表示具体页面，BUTTON表示按钮")
    private String type;

    @ApiModelProperty("http请求方式")
    private HttpMethod httpMethod;

    @ApiModelProperty("资源 对于菜单：表示路由")
    private String url;

    @ApiModelProperty("菜单图标（只有type是MENU、PAGE、BUTTON时适用）")
    private String icon;

    @ApiModelProperty("资源排序号")
    private Integer sequence;

    @ApiModelProperty("资源描述")
    private String description;
}
