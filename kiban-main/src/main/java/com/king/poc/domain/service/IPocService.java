package com.king.poc.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.poc.domain.entity.Poc;
import com.king.poc.dto.PocPageCondition;
import com.king.poc.vo.PregnancyVO;

import java.time.LocalDate;

/**
 * @author ZengL
 * @description poc服务接口
 * @since 2022/12/30
 */
public interface IPocService extends IService<Poc> {

    /**
     * 分页查询
     *
     * @param condition 分页条件
     * @return 分页数据
     */
    Page<Poc> page(PocPageCondition condition);

    /**
     * 根据code和name查询
     *
     * @param code code
     * @param name name
     * @return model
     */
    Poc selectByCodeAndName(String code, String name);

    /**
     * 初始化poc数据
     *
     * @param id   id
     * @param code code
     * @param name name
     */
    void initPocData(Long id, String code, String name);

    /**
     * 计算怀孕周期
     *
     * @param lastMenstruation 最后一次月经时间
     * @return 怀孕周期
     */
    PregnancyVO calculatePregnancy(LocalDate lastMenstruation);
}
