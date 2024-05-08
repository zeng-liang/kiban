package com.king.system.domain.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.system.domain.entity.Group;
import com.king.system.domain.mapper.GroupMapper;
import com.king.system.domain.service.IGroupService;
import com.king.system.dto.page.GroupPageCondition;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * @author ZengL
 * @description 用户组服务实现
 * @since 2024/1/31
 */
@Service
public class GroupServiceImpl extends ServiceImpl<GroupMapper, Group> implements IGroupService {

    @Override
    public Page<Group> page(GroupPageCondition condition) {
        Page<Group> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<Group> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), Group.class);
        queryWrapper.eq(Group::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        if (StringUtils.isNotBlank(condition.getGroupName())) {
            queryWrapper.like(Group::getName, condition.getGroupName());
        }
        if (StringUtils.isNotBlank(condition.getGroupCode())) {
            queryWrapper.like(Group::getCode, condition.getGroupCode());
        }
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public void initGroup(Long id, Long parent, String name, String code) {
        if (ObjectUtil.isNull(id) || this.getById(id) == null) {
            Group model = new Group();
            if (ObjectUtil.isNotNull(id)) {
                model.setId(id);
            }
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());

            model.setParent(parent);
            model.setName(name);
            model.setCode(code);
            this.save(model);
        }
    }

}
