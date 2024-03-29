package com.king.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseController;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.system.converter.RoleConverter;
import com.king.system.domain.entity.Role;
import com.king.system.domain.service.IRoleService;
import com.king.system.dto.RoleDTO;
import com.king.system.dto.page.RolePageCondition;
import com.king.system.vo.RoleVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 角色页面
 */
@RestController
@Api(tags = "角色页面")
@RequestMapping("role")
public class RoleController extends BaseController {

    @Resource
    private RoleConverter roleInfoConverter;
    @Resource
    private IRoleService roleService;

    @ApiOperation("角色-新增")
    @PostMapping
    public Result<RoleVO> save(@RequestBody RoleDTO dto) {
        Role model = this.roleInfoConverter.toModel(dto);
        this.roleService.save(model);
        return Result.build(this.roleInfoConverter.toVO(model));
    }

    @ApiOperation("角色-修改")
    @PutMapping
    public Result<RoleVO> update(@RequestBody RoleDTO dto) {
        Role model = this.roleInfoConverter.toModel(dto);
        this.roleService.updateById(model);
        return Result.build(this.roleInfoConverter.toVO(model));
    }

    @ApiOperation("角色-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.roleService.removeById(id);
        return Result.build();
    }

    @ApiOperation("角色-查询")
    @GetMapping("{id}")
    public Result<RoleVO> findById(@PathVariable long id) {
        Role model = this.roleService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.roleInfoConverter.toVO(model));
    }

    @ApiOperation("角色-分页查询")
    @PostMapping("page")
    public Result<PageResult<RoleVO>> findPage(@RequestBody @Valid final RolePageCondition condition) {
        Page<Role> page = this.roleService.page(condition);
        List<RoleVO> dictionaryItemBOList = this.roleInfoConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dictionaryItemBOList, page.getTotal()));
    }
}
