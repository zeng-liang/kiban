package com.king.system.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.system.domain.entity.Group;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户组表 Mapper 接口
 *
 * @author ZengL
 * @since 2020-04-14
 */
@Mapper
public interface GroupMapper extends BaseMapper<Group> {

}
