package com.king.system.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.entity.Role;
import com.king.system.domain.entity.RoleAuthority;
import com.king.system.domain.mapper.RoleAuthorityMapper;
import com.king.system.domain.service.IAuthorityService;
import com.king.system.domain.service.IRoleAuthorityService;
import com.king.system.domain.service.IRoleService;
import com.king.system.dto.page.RoleAuthorityPageCondition;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ZengL
 * @description 角色资源服务实现
 * @since 2024/1/31
 */
@Service
public class RoleAuthorityServiceImpl extends ServiceImpl<RoleAuthorityMapper, RoleAuthority> implements IRoleAuthorityService {

    @Resource
    private IAuthorityService authorityService;
    @Resource
    private IRoleService roleService;

    @Override
    public Page<RoleAuthority> page(RoleAuthorityPageCondition condition) {
        Page<RoleAuthority> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<RoleAuthority> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), RoleAuthority.class);
        queryWrapper.eq(RoleAuthority::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<RoleAuthority> selectByRoleIds(List<Long> roleIds) {
        LambdaQueryWrapper<RoleAuthority> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(RoleAuthority::getRoleId, roleIds);
        return this.baseMapper.selectList(queryWrapper);
    }

    @Override
    public void initRoleAuthority(Long roleId, Long authorityId) {
        if (this.getByRoleAndAuthorityId(roleId, authorityId) == null) {
            RoleAuthority model = new RoleAuthority();
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());

            model.setRoleId(roleId);
            model.setAuthorityId(authorityId);
            this.save(model);
        }
    }

    @Override
    public RoleAuthority getByRoleAndAuthorityId(Long roleId, Long authorityId) {
        LambdaQueryWrapper<RoleAuthority> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(RoleAuthority::getRoleId, roleId);
        queryWrapper.in(RoleAuthority::getAuthorityId, authorityId);
        queryWrapper.last("limit 1");
        return this.getOne(queryWrapper);

    }

    @Override
    public List<RoleAuthority> selectByAuthorityIds(List<Long> authorityIds) {
        LambdaQueryWrapper<RoleAuthority> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(RoleAuthority::getAuthorityId, authorityIds);
        return this.baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Authority> selectAuthorityByRoles(List<Long> roleIds) {
        List<RoleAuthority> roleAuthorities = this.selectByRoleIds(roleIds);
        if (CollectionUtils.isNotEmpty(roleAuthorities)) {
            List<Long> authorityIds = roleAuthorities.stream().map(RoleAuthority::getAuthorityId).collect(Collectors.toList());
            return this.authorityService.listByIds(authorityIds);
        }
        return new ArrayList<>();
    }

    @Override
    public List<Role> selectRolesByAuthorityIds(List<Long> authorityIds) {
        List<RoleAuthority> roleAuthorities = this.selectByAuthorityIds(authorityIds);
        if (CollectionUtils.isNotEmpty(roleAuthorities)) {
            List<Long> roleIds = roleAuthorities.stream().map(RoleAuthority::getRoleId).collect(Collectors.toList());
            return this.roleService.listByIds(roleIds);
        }
        return new ArrayList<>();
    }
}
