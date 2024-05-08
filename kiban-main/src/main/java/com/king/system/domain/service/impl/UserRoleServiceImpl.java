package com.king.system.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.mapper.UserRoleMapper;
import com.king.system.domain.service.IUserRoleService;
import com.king.system.dto.page.UserRolePageCondition;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @author ZengL
 * @description 用户角色服务实现
 * @since 2024/1/31
 */
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements IUserRoleService {

    @Override
    public Page<UserRole> page(UserRolePageCondition condition) {
        Page<UserRole> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<UserRole> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), UserRole.class);
        queryWrapper.eq(UserRole::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<UserRole> selectByUserId(Long userId) {
        LambdaQueryWrapper<UserRole> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserRole::getUserId, userId);
        return this.baseMapper.selectList(lambdaQueryWrapper);
    }

    @Override
    public void deleteByUserId(Long userId) {
        LambdaQueryWrapper<UserRole> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(UserRole::getUserId, userId);
        this.baseMapper.delete(lambdaQueryWrapper);
    }

    @Override
    public void initUserRole(Long userId, Long roleId) {
        if (this.getByUserAndRoleId(userId, roleId) == null) {
            UserRole model = new UserRole();
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());

            model.setUserId(userId);
            model.setRoleId(roleId);
            this.save(model);
        }
    }

    @Override
    public UserRole getByUserAndRoleId(Long userId, Long roleId) {
        LambdaQueryWrapper<UserRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(UserRole::getRoleId, roleId);
        queryWrapper.in(UserRole::getUserId, userId);
        queryWrapper.last("limit 1");
        return this.getOne(queryWrapper);
    }
}
