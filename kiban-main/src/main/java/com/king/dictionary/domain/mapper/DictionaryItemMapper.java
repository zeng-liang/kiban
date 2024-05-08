package com.king.dictionary.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.king.dictionary.domain.entity.DictionaryItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据字典数据项表Mapper 接口
 *
 * @author ZengL
 * @description 数据字典数据项表Mapper 接口
 * @since 2024-05-08
 */
@Mapper
public interface DictionaryItemMapper extends BaseMapper<DictionaryItem> {

}
