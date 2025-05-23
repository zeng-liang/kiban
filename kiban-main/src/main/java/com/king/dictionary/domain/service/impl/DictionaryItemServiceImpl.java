package com.king.dictionary.domain.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.dictionary.domain.entity.DictionaryItem;
import com.king.dictionary.domain.mapper.DictionaryItemMapper;
import com.king.dictionary.domain.service.IDictionaryItemService;
import com.king.dictionary.dto.page.DictionaryItemPageCondition;
import org.springframework.stereotype.Service;

import java.util.Date;

/**
 * 数据字典数据项表服务实现类
 *
 * @author ZengL
 * @description 数据字典数据项表服务实现类
 * @since 2024-05-08
 */
@Service
public class DictionaryItemServiceImpl extends ServiceImpl<DictionaryItemMapper, DictionaryItem> implements IDictionaryItemService {

    @Override
    public Page<DictionaryItem> page(DictionaryItemPageCondition condition) {
        Page<DictionaryItem> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<DictionaryItem> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), DictionaryItem.class);
        queryWrapper.eq(DictionaryItem::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public void initDictionaryItem(Long id, Long parent, Long type, String code, String name, int sequence) {
        if (ObjectUtil.isNull(id) || this.getById(id) == null) {
            DictionaryItem model = new DictionaryItem();
            if (ObjectUtil.isNotNull(id)) {
                model.setId(id);
            }
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());

            model.setParent(parent);
            model.setType(type);
            model.setCode(code);
            model.setName(name);
            model.setSequence(sequence);
            this.save(model);
        }
    }
}
