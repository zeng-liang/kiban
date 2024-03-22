package ${package.Controller};

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import javax.validation.constraints.NotEmpty;
import com.king.common.response.Result;
import com.king.common.response.PageResult;
import ${package.Service}.${table.serviceName};
import ${package.Entity}.${entity};
<#if restControllerStyle>
import org.springframework.web.bind.annotation.RestController;
<#else>
import org.springframework.stereotype.Controller;
</#if>
<#if superControllerClassPackage??>
import ${superControllerClassPackage};
</#if>
<#if swagger>
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
</#if>

import java.util.List;
import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * <p>
 * ${table.comment!}前端控制器
 * </p>
 *
 * @author ${author}
 * @since ${date}
 */
<#if restControllerStyle>
@RestController
<#else>
@Controller
</#if>
<#if swagger>
@Api(tags = "${table.comment!}页面")
</#if>
@RequestMapping("<#if package.ModuleName?? && package.ModuleName != "">/${package.ModuleName}</#if>/<#if controllerMappingHyphenStyle??>${controllerMappingHyphen}<#else>${table.entityPath}</#if>")
public class ${table.controllerName} {

    @Resource
    private ${table.serviceName} ${table.entityPath}Service;
    @Resource
    private ${entity}Converter ${table.entityPath}Converter;

    <#if swagger>
    @ApiOperation("${table.comment!}新增")
    <#else>
    /**
     * ${table.comment!}新增
     */
    </#if>
    @PostMapping
    public Result<${entity}VO> save(@Valid @RequestBody ${entity}DTO dto) {
        ${entity} model = this.${table.entityPath}Converter.toModel(dto);
        this.${table.entityPath}Service.save(model);
        return Result.build(this.${table.entityPath}Converter.toVO(model));
    }

    <#if swagger>
    @ApiOperation("${table.comment!}修改")
    <#else>
    /**
     * ${table.comment!}修改
     */
    </#if>
    @PutMapping
    public Result<${entity}VO> update(@Valid @RequestBody ${entity}DTO dto) {
        ${entity} model = this.${table.entityPath}Converter.toModel(dto);
        this.${table.entityPath}Service.updateById(model);
        return Result.build(this.${table.entityPath}Converter.toVO(model));
    }

    <#if swagger>
    @ApiOperation("${table.comment!}根据id删除")
    <#else>
    /**
     * ${table.comment!}根据id删除
     */
    </#if>
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable Long id) {
        this.${table.entityPath}Service.removeById(id);
        return Result.build();
    }

    <#if swagger>
    @ApiOperation("${table.comment!}根据id批量删除")
    <#else>
    /**
     * ${table.comment!}根据id批量删除
     */
    </#if>
    @PostMapping("del/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        this.${table.entityPath}Service.removeByIds(ids);
        return Result.build();
    }

    <#if swagger>
    @ApiOperation("${table.comment!}根据id查询单个数据")
    <#else>
    /**
     * ${table.comment!}根据id查询单个数据
     */
    </#if>
    @GetMapping("{id}")
    public Result<${entity}VO> findOne(@PathVariable Long id) {
        ${entity} model = this.${table.entityPath}Service.getById(id);
        return Result.build(this.${table.entityPath}Converter.toVO(model));
    }

    <#if swagger>
    @ApiOperation("${table.comment!}查询所有")
    <#else>
    /**
     * ${table.comment!}查询所有
     */
    </#if>
    @GetMapping
    public Result<List<${entity}VO>> findAll() {
        List<${entity}> models = this.${table.entityPath}Service.list();
        return Result.build(this.${table.entityPath}Converter.toListVO(models));
    }

    <#if swagger>
    @ApiOperation("${table.comment!}分页查询")
    <#else>
    /**
     * ${table.comment!}分页查询
     */
    </#if>
    @PostMapping("page")
    public Result<PageResult<${entity}VO>> findPage(@Valid @RequestBody ${entity}PageCondition condition) {
        Page<${entity}> page = this.${table.entityPath}Service.page(condition);
        List<${entity}VO> voList = this.${table.entityPath}Converter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(voList, page.getTotal()));
    }
}