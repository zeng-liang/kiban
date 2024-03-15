package com.king.system.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.system.domain.entity.Role;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色
 *
 * @author ZengL
 * @date 2019-04-02 17:26:16
 */
@Mapper
public interface RoleMapper extends BaseMapper<Role> {

}
