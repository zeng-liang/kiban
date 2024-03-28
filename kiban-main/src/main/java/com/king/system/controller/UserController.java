package com.king.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseController;
import com.king.common.model.BasePageCondition;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.system.converter.UserConverter;
import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.domain.entity.User;
import com.king.system.domain.service.IUserService;
import com.king.system.dto.UserDTO;
import com.king.system.dto.UserRegisterDTO;
import com.king.system.dto.page.UserPageCondition;
import com.king.system.vo.UserRegisterVO;
import com.king.system.vo.UserVO;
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
 * @description: 用户页面
 */
@RestController
@Api(tags = "用户页面")
@RequestMapping("user")
public class UserController extends BaseController {

    @Resource
    private UserConverter userConverter;
    @Resource
    private IUserService userService;

    @ApiOperation("新增")
    @PostMapping
    public Result<UserVO> save(@Valid @RequestBody UserDTO dto) {
        User model = this.userConverter.toModel(dto);
        this.userService.save(model);
        return Result.build(this.userConverter.toVO(model));
    }

    @ApiOperation("管理员添加用户")
    @PostMapping("add-user")
    public Result<UserRegisterVO> addUser(@Valid @RequestBody UserRegisterDTO dto) {
        UserRegisterDTO userRegisterDTO = new UserRegisterDTO();
        UserRegisterVO vo = this.userService.addUser(userRegisterDTO);
        return Result.build(vo);
    }

    @ApiOperation("修改")
    @PutMapping
    public Result<UserVO> update(@Valid @RequestBody UserDTO dto) {
        User model = this.userConverter.toModel(dto);
        this.userService.updateById(model);
        return Result.build(this.userConverter.toVO(model));
    }

    @ApiOperation("删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@Valid @PathVariable long id) {
        this.userService.delete(id);
        return Result.build();
    }

    @ApiOperation("查询")
    @GetMapping("{id}")
    public Result<UserVO> findById(@Valid @PathVariable long id) {
        User model = this.userService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.userConverter.toVO(model));
    }

    @ApiOperation("分页查询")
    @PostMapping("page")
    public Result<PageResult<UserVO>> findPage(@Valid @RequestBody final UserPageCondition condition) {
        Page<User> page = this.userService.page(condition);
        List<UserVO> dictionaryItemBOList = this.userConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dictionaryItemBOList, page.getTotal()));
    }

    @ApiOperation("当前登录用户查询")
    @PostMapping("login-user")
    public Result<PageResult<UserVO>> findLoginUsers(@Valid @RequestBody final BasePageCondition condition) {
        Page<User> page = this.userService.getLoginUsers(condition);
        List<UserVO> dictionaryItemBOList = this.userConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dictionaryItemBOList, page.getTotal()));
    }

    @ApiOperation("踢用户下线")
    @PostMapping("offline")
    public Result<PageResult<UserVO>> offline(@Valid @RequestBody final CurrentUser currentUser) {
        this.userService.offline(currentUser);
        return Result.build();
    }
}
