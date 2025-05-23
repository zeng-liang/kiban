package com.king.file.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.file.domain.entity.FileIndex;
import com.king.file.dto.page.FileIndexPageCondition;

/**
 * 文件对象关系服务类
 *
 * @author ZengL
 * @description 文件对象关系服务类
 * @since 2024-05-08
 */
public interface IFileIndexService extends IService<FileIndex> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<FileIndex> page(FileIndexPageCondition condition);
}
