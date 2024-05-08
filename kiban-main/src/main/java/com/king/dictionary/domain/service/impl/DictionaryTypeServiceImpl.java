package com.king.dictionary.domain.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.dictionary.domain.entity.DictionaryType;
import com.king.dictionary.domain.mapper.DictionaryTypeMapper;
import com.king.dictionary.domain.service.IDictionaryTypeService;
import com.king.dictionary.dto.page.DictionaryTypePageCondition;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 数据字典节点信息表服务实现类
 *
 * @author ZengL
 * @description 数据字典节点信息表服务实现类
 * @since 2024-05-08
 */
@Service
public class DictionaryTypeServiceImpl extends ServiceImpl<DictionaryTypeMapper, DictionaryType> implements IDictionaryTypeService {

    @Override
    public Page<DictionaryType> page(DictionaryTypePageCondition condition) {
        Page<DictionaryType> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<DictionaryType> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), DictionaryType.class);
        queryWrapper.eq(DictionaryType::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public void initDictionaryType(Long id, Long parent, String code, String name) {
        if (ObjectUtil.isNull(id) || this.getById(id) == null) {
            DictionaryType model = new DictionaryType();
            if (ObjectUtil.isNotNull(id)) {
                model.setId(id);
            }
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());

            model.setParent(parent);
            model.setCode(code);
            model.setName(name);
            this.save(model);
        }
    }
}
