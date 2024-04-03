package com.king.system.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.mapper.AuthorityMapper;
import com.king.system.dto.AuthorityDTO;
import com.king.system.vo.AuthorityVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 资源权限转换器
 */
@Component
public class AuthorityConverter extends BaseConverter<Authority, AuthorityDTO, AuthorityVO> {
    @Resource
    private AuthorityMapper authorityMapper;

    @Override
    public Authority toModel(AuthorityDTO dto) {
        Authority model;
        if (dto.isNew()) {
            model = new Authority();
        } else {
            model = this.authorityMapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public AuthorityVO toVO(Authority model) {
        AuthorityVO vo = new AuthorityVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }

}
