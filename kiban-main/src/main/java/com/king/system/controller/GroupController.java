package com.king.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseController;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.system.converter.GroupConverter;
import com.king.system.domain.entity.Group;
import com.king.system.domain.service.IGroupService;
import com.king.system.dto.GroupDTO;
import com.king.system.dto.page.GroupPageCondition;
import com.king.system.vo.GroupVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户组页面
 */
@RestController
@Api(tags = "用户组页面")
@RequestMapping("group")
public class GroupController extends BaseController {

    @Resource
    private GroupConverter groupInfoConverter;
    @Resource
    private IGroupService groupInfoService;

    @ApiOperation("用户组-新增")
    @PostMapping
    public Result<GroupVO> save(@RequestBody GroupDTO dto) {
        Group model = this.groupInfoConverter.toModel(dto);
        this.groupInfoService.save(model);
        return Result.build(this.groupInfoConverter.toVO(model));
    }

    @ApiOperation("用户组-修改")
    @PutMapping
    public Result<GroupVO> update(@RequestBody GroupDTO dto) {
        Group model = this.groupInfoConverter.toModel(dto);
        this.groupInfoService.updateById(model);
        return Result.build(this.groupInfoConverter.toVO(model));
    }

    @ApiOperation("用户组-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.groupInfoService.removeById(id);
        return Result.build();
    }

    @ApiOperation("用户组-查询")
    @GetMapping("{id}")
    public Result<GroupVO> findById(@PathVariable long id) {
        Group model = this.groupInfoService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.groupInfoConverter.toVO(model));
    }

    @ApiOperation("用户组-分页查询")
    @PostMapping("page")
    public Result<PageResult<GroupVO>> findPage(@RequestBody final GroupPageCondition condition) {
        Page<Group> page = this.groupInfoService.page(condition);
        List<GroupVO> dictionaryItemBOList = this.groupInfoConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dictionaryItemBOList, page.getTotal()));
    }
}
