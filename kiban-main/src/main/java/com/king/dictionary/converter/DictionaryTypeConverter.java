package com.king.dictionary.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.dictionary.domain.entity.DictionaryType;
import com.king.dictionary.domain.mapper.DictionaryTypeMapper;
import com.king.dictionary.dto.DictionaryTypeDTO;
import com.king.dictionary.vo.DictionaryTypeVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 数据字典节点信息表实体类转换器
 *
 * @author ZengL
 * @description 数据字典节点信息表实体类转换器
 * @since 2024-05-08
 */
@Component
public class DictionaryTypeConverter extends BaseConverter<DictionaryType, DictionaryTypeDTO, DictionaryTypeVO> {

    @Resource
    private DictionaryTypeMapper dictionaryTypeMapper;

    @Override
    public DictionaryType toModel(DictionaryTypeDTO dto) {
        DictionaryType model;
        if (dto.isNew()) {
            model = new DictionaryType();
        } else {
            model = this.dictionaryTypeMapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public DictionaryTypeVO toVO(DictionaryType model) {
        DictionaryTypeVO vo = new DictionaryTypeVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
