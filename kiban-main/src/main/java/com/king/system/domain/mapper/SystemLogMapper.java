package com.king.system.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.system.domain.entity.SystemLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统日志
 *
 * @author ZengL
 * @date 2019-04-02 17:26:16
 */
@Mapper
public interface SystemLogMapper extends BaseMapper<SystemLog> {

}
