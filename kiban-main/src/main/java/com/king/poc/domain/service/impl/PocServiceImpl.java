package com.king.poc.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.poc.domain.entity.Poc;
import com.king.poc.domain.mapper.PocMapper;
import com.king.poc.domain.service.IPocService;
import com.king.poc.dto.PocPageCondition;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;


/**
 * @author ZengL
 * @since: 2022/12/30
 * @description:
 */
@Slf4j
@Service
public class PocServiceImpl extends ServiceImpl<PocMapper, Poc> implements IPocService {

    @Override
    public Page<Poc> page(PocPageCondition condition) {
        LambdaQueryWrapper<Poc> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), Poc.class);
        queryWrapper.eq(Poc::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        Page<Poc> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public Poc selectByCodeAndName(String code, String name) {
        LambdaQueryWrapper<Poc> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Poc::getCode, code);
        queryWrapper.eq(Poc::getName, name);
        queryWrapper.last("limit 1");
        return this.baseMapper.selectOne(queryWrapper);
    }

    @Override
    public void initPocData(Long id, String code, String name) {
        if (this.selectByCodeAndName(code, name) == null) {
            Poc model = new Poc();
            if (id != null) {
                model.setId(id);
            }
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());
            
            model.setCode(code);
            model.setName(name);
            this.save(model);
        }
    }
}
