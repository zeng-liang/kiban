package com.king.system.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.system.domain.entity.SystemLog;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.mapper.SystemLogMapper;
import com.king.system.domain.service.ISystemLogService;
import com.king.system.dto.page.SystemLogPageCondition;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * @author ZengL
 * @since: 2024/1/31
 * @description: 系统日志
 */
@Service
public class SystemLogServiceImpl extends ServiceImpl<SystemLogMapper, SystemLog> implements ISystemLogService {

    @Override
    public Page<SystemLog> page(SystemLogPageCondition condition) {
        Page<SystemLog> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<SystemLog> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), UserRole.class);
        queryWrapper.eq(SystemLog::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        if (StringUtils.isNotBlank(condition.getName())) {
            queryWrapper.like(SystemLog::getName, condition.getName());
        }
        if (StringUtils.isNotBlank(condition.getUrl())) {
            queryWrapper.like(SystemLog::getUrl, condition.getUrl());
        }
        if (StringUtils.isNotBlank(condition.getIp())) {
            queryWrapper.like(SystemLog::getIp, condition.getIp());
        }
        if (ObjectUtils.isNotEmpty(condition.getStatus())) {
            queryWrapper.like(SystemLog::getIp, condition.getIp());
        }
        return this.baseMapper.selectPage(page, queryWrapper);
    }

}
