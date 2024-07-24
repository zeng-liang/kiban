package ${package.Parent}.dto;

<#list table.importPackages as pkg>
import ${pkg};
</#list>
import lombok.Data;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.king.common.model.BaseDTO;
import lombok.EqualsAndHashCode;

/**
 * ${table.comment!}前端传入DTO
 *
 * @author ${author}
 * @description ${table.comment!}前端传入DTO
 * @since ${date}
 */
@EqualsAndHashCode(callSuper = true)
@Data
<#if swagger>
@ApiModel("${table.comment!}DTO")
</#if>
public class ${entity}DTO extends BaseDTO {

    private static final long serialVersionUID = -1L;
<#-- ----------  BEGIN 字段循环遍历  ---------->
<#list table.fields as field>
    <#if field.propertyName != "id" && field.propertyName != "createUser" && field.propertyName != "createTime" && field.propertyName != "updateUser" && field.propertyName != "updateTime" && field.propertyName != "remark" && field.propertyName != "delFlag" >

    <#if field.comment!?length gt 0>
        <#if swagger>
    @ApiModelProperty("${field.comment}")
        <#else>
    /**
     * ${field.comment}
     */
        </#if>
    </#if>
    private ${field.propertyType} ${field.propertyName};
    </#if>
</#list>
<#------------  END 字段循环遍历  ---------->
}
