package com.king.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseController;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.system.converter.AuthorityConverter;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.service.IAuthorityService;
import com.king.system.dto.AuthorityDTO;
import com.king.system.dto.page.AuthorityPageCondition;
import com.king.system.vo.AuthorityVO;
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
 * @description: 资源权限页面
 */
@RestController
@Api(tags = "资源权限页面")
@RequestMapping("authority")
public class AuthorityController extends BaseController {

    @Resource
    private AuthorityConverter authorityConverter;
    @Resource
    private IAuthorityService authorityService;


    @ApiOperation("用户组-新增")
    @PostMapping
    public Result<AuthorityVO> save(@RequestBody AuthorityDTO dto) {
        Authority model = this.authorityConverter.toModel(dto);
        this.authorityService.save(model);
        return Result.build(this.authorityConverter.toVO(model));
    }

    @ApiOperation("用户组-修改")
    @PutMapping
    public Result<AuthorityVO> update(@RequestBody AuthorityDTO dto) {
        Authority model = this.authorityConverter.toModel(dto);
        this.authorityService.updateById(model);
        return Result.build(this.authorityConverter.toVO(model));
    }

    @ApiOperation("用户组-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.authorityService.removeById(id);
        return Result.build();
    }

    @ApiOperation("用户组-查询")
    @GetMapping("{id}")
    public Result<AuthorityVO> findById(@PathVariable long id) {
        Authority model = this.authorityService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.authorityConverter.toVO(model));
    }

    @ApiOperation("用户组-分页查询")
    @PostMapping("page")
    public Result<PageResult<AuthorityVO>> findPage(@RequestBody @Valid final AuthorityPageCondition condition) {
        Page<Authority> page = this.authorityService.page(condition);
        List<AuthorityVO> dictionaryItemBOList = this.authorityConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(dictionaryItemBOList, page.getTotal()));
    }
}
