package com.king.system.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.system.domain.entity.Group;
import com.king.system.dto.page.GroupPageCondition;

/**
 * 权限
 *
 * @author ZengL
 */
public interface IGroupService extends IService<Group> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<Group> page(GroupPageCondition condition);

    /**
     * 添加用户组
     *
     * @param id     id
     * @param parent 父组
     * @param name   名称
     * @param code   编号
     */
    void initGroup(Long id, Long parent, String name, String code);
}