package com.king.system.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.system.domain.entity.GroupUser;
import com.king.system.dto.page.GroupUserPageCondition;

/**
 * 权限
 *
 * @author ZengL
 */
public interface IGroupUserService extends IService<GroupUser> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<GroupUser> page(GroupUserPageCondition condition);

    /**
     * 初始化用户组用户
     *
     * @param groupId 用户组id
     * @param userId  用户id
     */
    void initGroupUser(Long groupId, Long userId);

    /**
     * 根据groupId和userId获取数据
     *
     * @param groupId groupId
     * @param userId  userId
     * @return 数据
     */
    GroupUser getByGroupAndUserId(Long groupId, Long userId);
}