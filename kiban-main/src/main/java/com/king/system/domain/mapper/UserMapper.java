package com.king.system.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.system.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户操作dao
 *
 * @author ZengL
 * @date 2019-04-02 17:26:16
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}
