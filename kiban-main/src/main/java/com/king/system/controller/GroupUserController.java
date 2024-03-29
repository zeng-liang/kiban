package com.king.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseController;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.system.converter.GroupUserConverter;
import com.king.system.domain.entity.GroupUser;
import com.king.system.domain.service.IGroupUserService;
import com.king.system.dto.GroupUserDTO;
import com.king.system.dto.page.GroupUserPageCondition;
import com.king.system.vo.GroupUserVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户组用户页面
 */
@RestController
@Api(tags = "用户组用户页面")
@RequestMapping("group-user")
public class GroupUserController extends BaseController {

    @Resource
    private GroupUserConverter groupUserConverter;
    @Resource
    private IGroupUserService groupUserService;

    @ApiOperation("用户组用户-新增")
    @PostMapping
    public Result<GroupUserVO> save(@RequestBody GroupUserDTO dto) {
        GroupUser model = this.groupUserConverter.toModel(dto);
        this.groupUserService.save(model);
        return Result.build(this.groupUserConverter.toVO(model));
    }

    @ApiOperation("用户组用户-修改")
    @PutMapping
    public Result<GroupUserVO> update(@RequestBody GroupUserDTO dto) {
        GroupUser model = this.groupUserConverter.toModel(dto);
        this.groupUserService.updateById(model);
        return Result.build(this.groupUserConverter.toVO(model));
    }

    @ApiOperation("用户组用户-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.groupUserService.removeById(id);
        return Result.build();
    }

    @ApiOperation("用户组用户-查询")
    @GetMapping("{id}")
    public Result<GroupUserVO> findById(@PathVariable long id) {
        GroupUser model = this.groupUserService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.groupUserConverter.toVO(model));
    }

    @ApiOperation("用户组用户-分页查询")
    @PostMapping("page")
    public Result<PageResult<GroupUserVO>> findPage(@RequestBody final GroupUserPageCondition condition) {
        Page<GroupUser> page = this.groupUserService.page(condition);
        List<GroupUserVO> dtoList = this.groupUserConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dtoList, page.getTotal()));
    }
}
