package com.king.dictionary.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.dictionary.converter.DictionaryTypeConverter;
import com.king.dictionary.domain.entity.DictionaryType;
import com.king.dictionary.domain.service.IDictionaryTypeService;
import com.king.dictionary.dto.DictionaryTypeDTO;
import com.king.dictionary.dto.page.DictionaryTypePageCondition;
import com.king.dictionary.vo.DictionaryTypeVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * 数据字典节点信息表前端控制器
 *
 * @author ZengL
 * @description 数据字典节点信息表前端控制器
 * @since 2024-05-08
 */
@RestController
@Api(tags = "数据字典节点信息表页面")
@RequestMapping("/dictionary-type")
public class DictionaryTypeController {

    @Resource
    private IDictionaryTypeService dictionaryTypeService;
    @Resource
    private DictionaryTypeConverter dictionaryTypeConverter;

    @ApiOperation("数据字典节点信息表-新增")
    @PostMapping
    public Result<DictionaryTypeVO> save(@Valid @RequestBody DictionaryTypeDTO dto) {
        DictionaryType model = this.dictionaryTypeConverter.toModel(dto);
        this.dictionaryTypeService.save(model);
        return Result.build(this.dictionaryTypeConverter.toVO(model));
    }

    @ApiOperation("数据字典节点信息表-修改")
    @PutMapping
    public Result<DictionaryTypeVO> update(@Valid @RequestBody DictionaryTypeDTO dto) {
        DictionaryType model = this.dictionaryTypeConverter.toModel(dto);
        this.dictionaryTypeService.updateById(model);
        return Result.build(this.dictionaryTypeConverter.toVO(model));
    }

    @ApiOperation("数据字典节点信息表-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable Long id) {
        this.dictionaryTypeService.removeById(id);
        return Result.success();
    }

    @ApiOperation("数据字典节点信息表-批量删除")
    @PostMapping("del/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        this.dictionaryTypeService.removeByIds(ids);
        return Result.success();
    }

    @ApiOperation("数据字典节点信息表-查询")
    @GetMapping("{id}")
    public Result<DictionaryTypeVO> findOne(@PathVariable Long id) {
        DictionaryType model = this.dictionaryTypeService.getById(id);
        return Result.build(this.dictionaryTypeConverter.toVO(model));
    }

    @ApiOperation("数据字典节点信息表-查询所有")
    @GetMapping
    public Result<List<DictionaryTypeVO>> findAll() {
        List<DictionaryType> models = this.dictionaryTypeService.list();
        return Result.build(this.dictionaryTypeConverter.toListVO(models));
    }

    @ApiOperation("数据字典节点信息表-分页查询")
    @PostMapping("page")
    public Result<PageResult<DictionaryTypeVO>> findPage(@Valid @RequestBody DictionaryTypePageCondition condition) {
        Page<DictionaryType> page = this.dictionaryTypeService.page(condition);
        List<DictionaryTypeVO> voList = this.dictionaryTypeConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(voList, page.getTotal()));
    }
}
