package com.king.poc.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.poc.domain.entity.Poc;
import com.king.poc.domain.mapper.PocMapper;
import com.king.poc.dto.PocDTO;
import com.king.poc.vo.PocVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @description poc转换器
 * @since 2022/11/4
 */
@Component
public class PocConverter extends BaseConverter<Poc, PocDTO, PocVO> {
    @Resource
    private PocMapper pocMapper;

    @Override
    public Poc toModel(PocDTO dto) {
        Poc model;
        if (dto.isNew()) {
            model = new Poc();
        } else {
            model = this.pocMapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public PocVO toVO(Poc model) {
        PocVO vo = new PocVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }

}
