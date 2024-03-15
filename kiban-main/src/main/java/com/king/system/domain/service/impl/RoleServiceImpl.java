package com.king.system.domain.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.system.domain.entity.Role;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.mapper.RoleMapper;
import com.king.system.domain.service.IRoleService;
import com.king.system.domain.service.IUserRoleService;
import com.king.system.dto.page.RolePageCondition;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 角色服务
 *
 * @author ZengL
 */
@Service
@Slf4j
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements IRoleService {

    @Resource
    private IUserRoleService userRoleService;

    @Override
    public List<Role> selectByUserId(Long userId) {
        List<UserRole> userRoleEntities = this.userRoleService.selectByUserId(userId);
        if (CollectionUtils.isEmpty(userRoleEntities)) {
            return new ArrayList<>();
        } else {
            List<Long> roleIds = userRoleEntities.stream().map(UserRole::getRoleId).collect(Collectors.toList());
            return this.baseMapper.selectBatchIds(roleIds);
        }
    }

    @Override
    public Page<Role> page(RolePageCondition condition) {
        Page<Role> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<Role> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), Role.class);
        queryWrapper.eq(Role::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        if (StringUtils.isNotBlank(condition.getRoleName())) {
            queryWrapper.like(Role::getName, condition.getRoleName());
        }
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public void initRole(Long id, String name, String type, String description) {
        if (ObjectUtil.isNull(id) || this.getById(id) == null) {
            Role model = new Role();
            if (ObjectUtil.isNotNull(id)) {
                model.setId(id);
            }
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());

            model.setName(name);
            model.setType(type);
            model.setDescription(description);
            this.save(model);
        }
    }
}
