package com.king.system.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.system.domain.entity.SystemLog;
import com.king.system.dto.page.SystemLogPageCondition;

/**
 * 权限
 *
 * @author ZengL
 */
public interface ISystemLogService extends IService<SystemLog> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<SystemLog> page(SystemLogPageCondition condition);
}