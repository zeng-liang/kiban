package com.king.system.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.system.domain.entity.GroupUser;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.mapper.GroupUserMapper;
import com.king.system.domain.service.IGroupUserService;
import com.king.system.dto.page.GroupUserPageCondition;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @author ZengL
 * @description 用户组用户服务实现
 * @since 2024/1/31
 */
@Service
public class GroupUserServiceImpl extends ServiceImpl<GroupUserMapper, GroupUser> implements IGroupUserService {

    @Override
    public Page<GroupUser> page(GroupUserPageCondition condition) {
        Page<GroupUser> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<GroupUser> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), UserRole.class);
        queryWrapper.eq(GroupUser::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public void initGroupUser(Long groupId, Long userId) {
        if (this.getByGroupAndUserId(groupId, userId) == null) {
            GroupUser model = new GroupUser();
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());

            model.setGroupId(groupId);
            model.setUserId(userId);
            this.save(model);
        }
    }

    @Override
    public GroupUser getByGroupAndUserId(Long groupId, Long userId) {
        LambdaQueryWrapper<GroupUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(GroupUser::getGroupId, groupId);
        queryWrapper.in(GroupUser::getUserId, userId);
        queryWrapper.last("limit 1");
        return this.getOne(queryWrapper);

    }

}
