package ${package.Entity};

import com.king.common.model.MybatisBaseEntity;
<#list table.importPackages as pkg>
import ${pkg};
</#list>
<#if swagger>
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
</#if>
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * ${table.comment!}实体类
 *
 * @author      ${author}
 * @description ${table.comment!}实体类
 * @since       ${date}
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@TableName("${schemaName}${table.name}")
<#if swagger>
@ApiModel("${table.comment!}实体类")
</#if>
public class ${entity} extends MybatisBaseEntity {

<#if entitySerialVersionUID>
    private static final long serialVersionUID = -1L;
</#if>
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
    @TableField("${field.annotationColumnName}")
    private ${field.propertyType} ${field.propertyName};
    </#if>
</#list>
<#------------  END 字段循环遍历  ---------->
}
