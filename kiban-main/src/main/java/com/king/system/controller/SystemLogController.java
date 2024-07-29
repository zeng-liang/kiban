package com.king.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseController;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.system.converter.SystemLogConverter;
import com.king.system.domain.entity.SystemLog;
import com.king.system.domain.service.ISystemLogService;
import com.king.system.dto.SystemLogDTO;
import com.king.system.dto.page.SystemLogPageCondition;
import com.king.system.vo.SystemLogVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author ZengL
 * @description 系统日志
 * @since 2023/11/1
 */
@RestController
@Api(tags = "系统日志页面")
@RequestMapping("sys-log")
public class SystemLogController extends BaseController {

    @Resource
    private SystemLogConverter systemLogConverter;
    @Resource
    private ISystemLogService systemLogService;

    @ApiOperation("系统日志-新增")
    @PostMapping
    public Result<SystemLogVO> save(@RequestBody SystemLogDTO dto) {
        SystemLog model = this.systemLogConverter.toModel(dto);
        this.systemLogService.save(model);
        return Result.build(this.systemLogConverter.toVO(model));
    }

    @ApiOperation("系统日志-修改")
    @PutMapping
    public Result<SystemLogVO> update(@RequestBody SystemLogDTO dto) {
        SystemLog model = this.systemLogConverter.toModel(dto);
        this.systemLogService.updateById(model);
        return Result.build(this.systemLogConverter.toVO(model));
    }

    @ApiOperation("系统日志-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.systemLogService.removeById(id);
        return Result.success();
    }

    @ApiOperation("系统日志-查询")
    @GetMapping("{id}")
    public Result<SystemLogVO> findById(@PathVariable long id) {
        SystemLog model = this.systemLogService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.systemLogConverter.toVO(model));
    }

    @ApiOperation("系统日志-分页查询")
    @PostMapping("page")
    public Result<PageResult<SystemLogVO>> findPage(@RequestBody final SystemLogPageCondition condition) {
        Page<SystemLog> page = this.systemLogService.page(condition);
        List<SystemLogVO> dtoList = this.systemLogConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dtoList, page.getTotal()));
    }
}
