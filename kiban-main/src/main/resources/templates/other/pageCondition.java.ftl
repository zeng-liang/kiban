package ${package.Parent}.dto.page;

<#list table.importPackages as pkg>
import ${pkg};
</#list>
import com.king.common.model.BasePageCondition;
import lombok.Data;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.EqualsAndHashCode;

/**
 * ${table.comment!}分页参数
 *
 * @author ${author}
 * @description ${table.comment!}分页参数
 * @since ${date}
 */
@EqualsAndHashCode(callSuper = true)
@Data
<#if swagger>
@ApiModel("${table.comment!}分页查询条件")
</#if>
public class ${entity}PageCondition extends BasePageCondition {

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
