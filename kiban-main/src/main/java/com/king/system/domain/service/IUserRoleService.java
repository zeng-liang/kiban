package com.king.system.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.system.domain.entity.UserRole;
import com.king.system.dto.page.UserRolePageCondition;

import java.util.List;

/**
 * 权限
 *
 * @author ZengL
 */
public interface IUserRoleService extends IService<UserRole> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<UserRole> page(UserRolePageCondition condition);

    /**
     * 根据用户获取角色
     *
     * @param id 用户id
     * @return 角色
     */
    List<UserRole> selectByUserId(Long id);

    /**
     * 根据用户删除
     *
     * @param userId 用户
     */
    void deleteByUserId(Long userId);

    /**
     * 初始化用户角色
     *
     * @param userId 用户id
     * @param roleId 角色id
     */
    void initUserRole(Long userId, Long roleId);

    /**
     * 根据userId和roleId查询数据
     *
     * @param userId userId
     * @param roleId roleId
     * @return 数据
     */
    UserRole getByUserAndRoleId(Long userId, Long roleId);
}