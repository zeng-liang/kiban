package com.king.dictionary.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.dictionary.converter.DictionaryItemConverter;
import com.king.dictionary.domain.entity.DictionaryItem;
import com.king.dictionary.domain.service.IDictionaryItemService;
import com.king.dictionary.dto.DictionaryItemDTO;
import com.king.dictionary.dto.page.DictionaryItemPageCondition;
import com.king.dictionary.vo.DictionaryItemVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * 数据字典数据项表前端控制器
 *
 * @author ZengL
 * @description 数据字典数据项表前端控制器
 * @since 2024-05-08
 */
@RestController
@Api(tags = "数据字典数据项表页面")
@RequestMapping("/dictionary-item")
public class DictionaryItemController {

    @Resource
    private IDictionaryItemService dictionaryItemService;
    @Resource
    private DictionaryItemConverter dictionaryItemConverter;

    @ApiOperation("数据字典数据项表-新增")
    @PostMapping
    public Result<DictionaryItemVO> save(@Valid @RequestBody DictionaryItemDTO dto) {
        DictionaryItem model = this.dictionaryItemConverter.toModel(dto);
        this.dictionaryItemService.save(model);
        return Result.build(this.dictionaryItemConverter.toVO(model));
    }

    @ApiOperation("数据字典数据项表-修改")
    @PutMapping
    public Result<DictionaryItemVO> update(@Valid @RequestBody DictionaryItemDTO dto) {
        DictionaryItem model = this.dictionaryItemConverter.toModel(dto);
        this.dictionaryItemService.updateById(model);
        return Result.build(this.dictionaryItemConverter.toVO(model));
    }

    @ApiOperation("数据字典数据项表-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable Long id) {
        this.dictionaryItemService.removeById(id);
        return Result.success();
    }

    @ApiOperation("数据字典数据项表-批量删除")
    @PostMapping("del/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        this.dictionaryItemService.removeByIds(ids);
        return Result.success();
    }

    @ApiOperation("数据字典数据项表-查询")
    @GetMapping("{id}")
    public Result<DictionaryItemVO> findOne(@PathVariable Long id) {
        DictionaryItem model = this.dictionaryItemService.getById(id);
        return Result.build(this.dictionaryItemConverter.toVO(model));
    }

    @ApiOperation("数据字典数据项表-查询所有")
    @GetMapping
    public Result<List<DictionaryItemVO>> findAll() {
        List<DictionaryItem> models = this.dictionaryItemService.list();
        return Result.build(this.dictionaryItemConverter.toListVO(models));
    }

    @ApiOperation("数据字典数据项表-分页查询")
    @PostMapping("page")
    public Result<PageResult<DictionaryItemVO>> findPage(@Valid @RequestBody DictionaryItemPageCondition condition) {
        Page<DictionaryItem> page = this.dictionaryItemService.page(condition);
        List<DictionaryItemVO> voList = this.dictionaryItemConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(voList, page.getTotal()));
    }
}
