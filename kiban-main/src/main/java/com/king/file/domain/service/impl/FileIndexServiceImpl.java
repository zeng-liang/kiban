package com.king.file.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.file.domain.entity.FileIndex;
import com.king.file.domain.mapper.FileIndexMapper;
import com.king.file.domain.service.IFileIndexService;
import com.king.file.dto.page.FileIndexPageCondition;
import org.springframework.stereotype.Service;

/**
 * 文件对象关系服务实现类
 *
 * @author ZengL
 * @description 文件对象关系服务实现类
 * @since 2024-05-08
 */
@Service
public class FileIndexServiceImpl extends ServiceImpl<FileIndexMapper, FileIndex> implements IFileIndexService {

    @Override
    public Page<FileIndex> page(FileIndexPageCondition condition) {
        Page<FileIndex> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<FileIndex> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), FileIndex.class);
        queryWrapper.eq(FileIndex::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        return this.baseMapper.selectPage(page, queryWrapper);
    }
}
