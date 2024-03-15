package com.king.system.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.system.domain.entity.Role;
import com.king.system.dto.page.RolePageCondition;

import java.util.List;

/**
 * 角色
 *
 * @author ZengL
 */
public interface IRoleService extends IService<Role> {

    /**
     * 根据用户获取角色
     *
     * @param userId 用户
     * @return 角色
     */
    List<Role> selectByUserId(Long userId);

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<Role> page(RolePageCondition condition);

    /**
     * 角色添加
     *
     * @param id          id
     * @param name        name
     * @param type        type
     * @param description 描述
     */
    void initRole(Long id, String name, String type, String description);
}