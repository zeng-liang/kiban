package com.king.minio.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.minio.domain.entity.MinioObject;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author ZengL
 * @description minioMapper
 * @since 2022/12/30
 */
@Mapper
public interface MinioObjectMapper extends BaseMapper<MinioObject> {
}
