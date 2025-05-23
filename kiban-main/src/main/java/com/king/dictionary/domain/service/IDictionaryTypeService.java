package com.king.dictionary.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.dictionary.domain.entity.DictionaryType;
import com.king.dictionary.dto.page.DictionaryTypePageCondition;

/**
 * 数据字典节点信息表服务类
 *
 * @author ZengL
 * @description 数据字典节点信息表服务类
 * @since 2024-05-08
 */
public interface IDictionaryTypeService extends IService<DictionaryType> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<DictionaryType> page(DictionaryTypePageCondition condition);

    /**
     * 初始化数据字典节点信息
     *
     * @param id     id
     * @param parent 父节点
     * @param code   节点编码,全局编码唯一,不可编辑
     * @param name   数据节点名称
     */
    void initDictionaryType(Long id, Long parent, String code, String name);
}
