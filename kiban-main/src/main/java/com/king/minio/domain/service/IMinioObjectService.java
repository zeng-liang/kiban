package com.king.minio.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.minio.domain.entity.MinioObject;
import com.king.minio.dto.MinioObjectPageCondition;

import java.util.List;

/**
 * @author ZengL
 * @description minio服务接口
 * @since 2022/12/30
 */
public interface IMinioObjectService extends IService<MinioObject> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<MinioObject> page(MinioObjectPageCondition condition);

    /**
     * 根据文件md5获取文件信息
     *
     * @param md5 文件md5
     * @return 文件信息
     */
    List<MinioObject> findByMd5(String md5);
}
