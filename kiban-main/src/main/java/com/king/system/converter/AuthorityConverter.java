package com.king.system.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.mapper.AuthorityMapper;
import com.king.system.dto.AuthorityDTO;
import com.king.system.vo.AuthorityMenuVO;
import com.king.system.vo.AuthorityVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    /**
     * 资源菜单转换
     *
     * @param model 资源
     * @return 菜单
     */
    public AuthorityMenuVO toAuthorityMenu(Authority model) {
        AuthorityMenuVO vo = new AuthorityMenuVO();
        BeanUtils.copyProperties(model, vo);
        Optional.ofNullable(model.getParent())
                .ifPresent(vo::setParent);
        vo.setName(model.getName());
        vo.setUrl(model.getUrl());
        vo.setIcon(model.getIcon());
        vo.setSequence(model.getSequence());
        return vo;
    }

    /**
     * 资源菜单列表转换
     *
     * @param modelList 资源列表
     * @return 菜单列表
     */
    public final List<AuthorityMenuVO> toListAuthorityMenu(final List<Authority> modelList) {
        if (CollectionUtils.isEmpty(modelList)) {
            return Collections.emptyList();
        }
        return modelList.stream().map(this::toAuthorityMenu).collect(Collectors.toList());
    }


}
