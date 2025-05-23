package com.king.poc.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.poc.domain.entity.Poc;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author ZengL
 * @description PocMapper
 * @since 2022/11/4
 */
@Mapper
public interface PocMapper extends BaseMapper<Poc> {

}
