package com.king.system.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.entity.Role;
import com.king.system.domain.entity.RoleAuthority;
import com.king.system.dto.page.RoleAuthorityPageCondition;

import java.util.List;

/**
 * 权限
 *
 * @author ZengL
 */
public interface IRoleAuthorityService extends IService<RoleAuthority> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<RoleAuthority> page(RoleAuthorityPageCondition condition);

    /**
     * 根据角色列表查询资源角色关系
     *
     * @param roleIds 角色
     * @return 资源角色关系
     */
    List<RoleAuthority> selectByRoleIds(List<Long> roleIds);

    /**
     * 初始化权限资源
     *
     * @param roleId      角色id
     * @param authorityId 权限id
     */
    void initRoleAuthority(Long roleId, Long authorityId);

    /**
     * 根据role和authority的id查询数据
     *
     * @param roleId      roleId
     * @param authorityId authorityId
     * @return 数据
     */
    RoleAuthority getByRoleAndAuthorityId(Long roleId, Long authorityId);

    /**
     * 根据资源列表查询资源角色关系
     *
     * @param authorityIds 资源
     * @return 资源角色关系
     */
    List<RoleAuthority> selectByAuthorityIds(List<Long> authorityIds);

    /**
     * 根据角色id查询资源
     *
     * @param roleIds 角色ids
     * @return 资源
     */
    List<Authority> selectAuthorityByRoles(List<Long> roleIds);

    /**
     * 根据资源id角色
     *
     * @param authorityIds 资源ids
     * @return 角色
     */
    List<Role> selectRolesByAuthorityIds(List<Long> authorityIds);
}