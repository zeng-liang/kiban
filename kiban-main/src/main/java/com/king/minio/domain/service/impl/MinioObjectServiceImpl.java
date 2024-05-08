package com.king.minio.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.minio.domain.entity.MinioObject;
import com.king.minio.domain.mapper.MinioObjectMapper;
import com.king.minio.domain.service.IMinioObjectService;
import com.king.minio.dto.MinioObjectPageCondition;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author ZengL
 * @description minio 服务实现
 * @since 2022/12/30
 */
@Slf4j
@Service
public class MinioObjectServiceImpl extends ServiceImpl<MinioObjectMapper, MinioObject> implements IMinioObjectService {

    @Override
    public Page<MinioObject> page(MinioObjectPageCondition condition) {
        LambdaQueryWrapper<MinioObject> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), MinioObject.class);
        queryWrapper.eq(MinioObject::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        Page<MinioObject> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<MinioObject> findByMd5(String md5) {
        LambdaQueryWrapper<MinioObject> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MinioObject::getFileMd5, md5);
        return this.baseMapper.selectList(queryWrapper);
    }
}
