package com.king.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseController;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.system.converter.RoleAuthorityConverter;
import com.king.system.domain.entity.RoleAuthority;
import com.king.system.domain.service.IRoleAuthorityService;
import com.king.system.dto.RoleAuthorityDTO;
import com.king.system.dto.page.RoleAuthorityPageCondition;
import com.king.system.setup.InitCommonSystem;
import com.king.system.vo.RoleAuthorityVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * @author ZengL
 * @description 用户角色页面
 * @since 2023/11/1
 */
@RestController
@Api(tags = "角色资源页面")
@RequestMapping("role-authority")
public class RoleAuthorityController extends BaseController {

    @Resource
    private RoleAuthorityConverter roleAuthorityConverter;
    @Resource
    private IRoleAuthorityService roleAuthorityService;
    @Resource
    private InitCommonSystem initCommonSystem;

    @ApiOperation("用户角色-新增")
    @PostMapping
    public Result<RoleAuthorityVO> save(@RequestBody RoleAuthorityDTO dto) {
        RoleAuthority model = this.roleAuthorityConverter.toModel(dto);
        this.roleAuthorityService.save(model);
        CompletableFuture.runAsync(() -> this.initCommonSystem.loadRoleAuthority(null));
        return Result.build(this.roleAuthorityConverter.toVO(model));
    }

    @ApiOperation("用户角色-修改")
    @PutMapping
    public Result<RoleAuthorityVO> update(@RequestBody RoleAuthorityDTO dto) {
        RoleAuthority model = this.roleAuthorityConverter.toModel(dto);
        this.roleAuthorityService.updateById(model);
        CompletableFuture.runAsync(() -> this.initCommonSystem.loadRoleAuthority(null));
        return Result.build(this.roleAuthorityConverter.toVO(model));
    }

    @ApiOperation("用户角色-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.roleAuthorityService.removeById(id);
        CompletableFuture.runAsync(() -> this.initCommonSystem.loadRoleAuthority(null));
        return Result.success();
    }

    @ApiOperation("用户角色-查询")
    @GetMapping("{id}")
    public Result<RoleAuthorityVO> findById(@PathVariable long id) {
        RoleAuthority model = this.roleAuthorityService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.roleAuthorityConverter.toVO(model));
    }

    @ApiOperation("用户角色-分页查询")
    @PostMapping("page")
    public Result<PageResult<RoleAuthorityVO>> findPage(@RequestBody final RoleAuthorityPageCondition condition) {
        Page<RoleAuthority> page = this.roleAuthorityService.page(condition);
        List<RoleAuthorityVO> dtoList = this.roleAuthorityConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dtoList, page.getTotal()));
    }
}
