package com.king.file.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.file.domain.entity.FileSharding;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文件分片Mapper接口
 *
 * @author ZengL
 * @description 文件分片Mapper接口
 * @since 2024-05-28
 */
@Mapper
public interface FileShardingMapper extends BaseMapper<FileSharding> {

}
