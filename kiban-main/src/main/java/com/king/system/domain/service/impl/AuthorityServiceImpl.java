package com.king.system.domain.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.mapper.AuthorityMapper;
import com.king.system.domain.service.IAuthorityService;
import com.king.system.dto.page.AuthorityPageCondition;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static com.king.common.constants.BizConstant.*;

/**
 * 权限service
 *
 * @author ZengL
 * @date 2019-04-02 17:26:16
 */
@Service
@Slf4j
public class AuthorityServiceImpl extends ServiceImpl<AuthorityMapper, Authority> implements IAuthorityService {

    @Override
    public Page<Authority> page(AuthorityPageCondition condition) {
        Page<Authority> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<Authority> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), Authority.class);
        queryWrapper.eq(Authority::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        if (StringUtils.isNotBlank(condition.getAuthorityName())) {
            queryWrapper.like(Authority::getName, condition.getAuthorityName());
        }
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<Authority> selectMenusByIds(List<Long> ids) {
        LambdaQueryWrapper<Authority> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(Authority::getType, Arrays.asList(MENU, PAGE, BUTTON));
        if (CollectionUtils.isNotEmpty(ids)) {
            queryWrapper.in(Authority::getId, ids);
        }
        return this.baseMapper.selectList(queryWrapper);
    }

    @Override
    public void initAuthority(Long id, Long parent, String name, String type, String httpMethod, String url, String icon, Integer sequence, String description) {
        if (ObjectUtil.isNull(id) || this.getById(id) == null) {
            Authority model = new Authority();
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
            model.setType(type);
            model.setHttpMethod(httpMethod);
            model.setUrl(url);
            model.setIcon(icon);
            model.setSequence(sequence);
            model.setDescription(description);
            this.save(model);
        }
    }

}
