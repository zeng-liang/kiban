package com.king.file.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.file.converter.FileIndexConverter;
import com.king.file.domain.entity.FileIndex;
import com.king.file.domain.service.IFileIndexService;
import com.king.file.dto.FileIndexDTO;
import com.king.file.dto.page.FileIndexPageCondition;
import com.king.file.vo.FileIndexVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * 文件对象关系前端控制器
 *
 * @author ZengL
 * @description 文件对象关系前端控制器
 * @since 2024-05-08
 */
@RestController
@Api(tags = "文件对象关系页面")
@RequestMapping("/file-index")
public class FileIndexController {

    @Resource
    private IFileIndexService fileIndexService;
    @Resource
    private FileIndexConverter fileIndexConverter;

    @ApiOperation("文件对象关系-新增")
    @PostMapping
    public Result<FileIndexVO> save(@Valid @RequestBody FileIndexDTO dto) {
        FileIndex model = this.fileIndexConverter.toModel(dto);
        this.fileIndexService.save(model);
        return Result.build(this.fileIndexConverter.toVO(model));
    }

    @ApiOperation("文件对象关系-修改")
    @PutMapping
    public Result<FileIndexVO> update(@Valid @RequestBody FileIndexDTO dto) {
        FileIndex model = this.fileIndexConverter.toModel(dto);
        this.fileIndexService.updateById(model);
        return Result.build(this.fileIndexConverter.toVO(model));
    }

    @ApiOperation("文件对象关系-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable Long id) {
        this.fileIndexService.removeById(id);
        return Result.build();
    }

    @ApiOperation("文件对象关系-批量删除")
    @PostMapping("del/batch")
    public Result<Void> deleteBatch(@RequestBody List<Long> ids) {
        this.fileIndexService.removeByIds(ids);
        return Result.build();
    }

    @ApiOperation("文件对象关系-查询")
    @GetMapping("{id}")
    public Result<FileIndexVO> findOne(@PathVariable Long id) {
        FileIndex model = this.fileIndexService.getById(id);
        return Result.build(this.fileIndexConverter.toVO(model));
    }

    @ApiOperation("文件对象关系-查询所有")
    @GetMapping
    public Result<List<FileIndexVO>> findAll() {
        List<FileIndex> models = this.fileIndexService.list();
        return Result.build(this.fileIndexConverter.toListVO(models));
    }

    @ApiOperation("文件对象关系-分页查询")
    @PostMapping("page")
    public Result<PageResult<FileIndexVO>> findPage(@Valid @RequestBody FileIndexPageCondition condition) {
        Page<FileIndex> page = this.fileIndexService.page(condition);
        List<FileIndexVO> voList = this.fileIndexConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(voList, page.getTotal()));
    }
}
