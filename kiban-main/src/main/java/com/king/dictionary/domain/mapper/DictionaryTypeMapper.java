package com.king.dictionary.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.dictionary.domain.entity.DictionaryType;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据字典节点信息表Mapper 接口
 *
 * @author ZengL
 * @description 数据字典节点信息表Mapper 接口
 * @since 2024-05-08
 */
@Mapper
public interface DictionaryTypeMapper extends BaseMapper<DictionaryType> {

}
