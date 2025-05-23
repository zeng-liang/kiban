package com.king.dictionary.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.dictionary.domain.entity.DictionaryItem;
import com.king.dictionary.dto.page.DictionaryItemPageCondition;

/**
 * 数据字典数据项表服务类
 *
 * @author ZengL
 * @description 数据字典数据项表服务类
 * @since 2024-05-08
 */
public interface IDictionaryItemService extends IService<DictionaryItem> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<DictionaryItem> page(DictionaryItemPageCondition condition);

    /**
     * 初始化数据字典数据项
     *
     * @param id       id
     * @param parent   父节点
     * @param type     所属节点t_dictionary_type主键
     * @param code     节点编码,同类型下唯一,不可编辑
     * @param name     数据项名称
     * @param sequence 排序
     */
    void initDictionaryItem(Long id, Long parent, Long type, String code, String name, int sequence);
}
