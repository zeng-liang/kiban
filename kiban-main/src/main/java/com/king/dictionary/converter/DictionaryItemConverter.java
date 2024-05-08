package com.king.dictionary.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.dictionary.domain.entity.DictionaryItem;
import com.king.dictionary.domain.mapper.DictionaryItemMapper;
import com.king.dictionary.dto.DictionaryItemDTO;
import com.king.dictionary.vo.DictionaryItemVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 数据字典数据项表实体类转换器
 *
 * @author ZengL
 * @description 数据字典数据项表实体类转换器
 * @since 2024-05-08
 */
@Component
public class DictionaryItemConverter extends BaseConverter<DictionaryItem, DictionaryItemDTO, DictionaryItemVO> {

    @Resource
    private DictionaryItemMapper dictionaryItemMapper;

    @Override
    public DictionaryItem toModel(DictionaryItemDTO dto) {
        DictionaryItem model;
        if (dto.isNew()) {
            model = new DictionaryItem();
        } else {
            model = this.dictionaryItemMapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public DictionaryItemVO toVO(DictionaryItem model) {
        DictionaryItemVO vo = new DictionaryItemVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
