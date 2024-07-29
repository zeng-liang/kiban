package com.king.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseController;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.system.converter.UserRoleConverter;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.service.IUserRoleService;
import com.king.system.dto.UserRoleDTO;
import com.king.system.dto.page.UserRolePageCondition;
import com.king.system.vo.UserRoleVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author ZengL
 * @description 用户角色页面
 * @since 2023/11/1
 */
@RestController
@Api(tags = "用户角色页面")
@RequestMapping("user-role")
public class UserRoleController extends BaseController {

    @Resource
    private UserRoleConverter userRoleConverter;
    @Resource
    private IUserRoleService userRoleService;

    @ApiOperation("用户角色-新增")
    @PostMapping
    public Result<UserRoleVO> save(@RequestBody UserRoleDTO dto) {
        UserRole model = this.userRoleConverter.toModel(dto);
        this.userRoleService.save(model);
        return Result.build(this.userRoleConverter.toVO(model));
    }

    @ApiOperation("用户角色-修改")
    @PutMapping
    public Result<UserRoleVO> update(@RequestBody UserRoleDTO dto) {
        UserRole model = this.userRoleConverter.toModel(dto);
        this.userRoleService.updateById(model);
        return Result.build(this.userRoleConverter.toVO(model));
    }

    @ApiOperation("用户角色-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.userRoleService.removeById(id);
        return Result.success();
    }

    @ApiOperation("用户角色-查询")
    @GetMapping("{id}")
    public Result<UserRoleVO> findById(@PathVariable long id) {
        UserRole model = this.userRoleService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.userRoleConverter.toVO(model));
    }

    @ApiOperation("用户角色-分页查询")
    @PostMapping("page")
    public Result<PageResult<UserRoleVO>> findPage(@RequestBody final UserRolePageCondition condition) {
        Page<UserRole> page = this.userRoleService.page(condition);
        List<UserRoleVO> dtoList = this.userRoleConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dtoList, page.getTotal()));
    }
}
