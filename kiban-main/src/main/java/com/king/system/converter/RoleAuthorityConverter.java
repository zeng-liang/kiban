package com.king.system.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.RoleAuthority;
import com.king.system.domain.service.IRoleAuthorityService;
import com.king.system.dto.RoleAuthorityDTO;
import com.king.system.vo.RoleAuthorityVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 角色资源转换器
 */
@Component
public class RoleAuthorityConverter extends BaseConverter<RoleAuthority, RoleAuthorityDTO, RoleAuthorityVO> {
    @Resource
    private IRoleAuthorityService roleAuthorityService;

    @Override
    public RoleAuthority toModel(RoleAuthorityDTO dto) {
        RoleAuthority model;
        if (dto.isNew()) {
            model = new RoleAuthority();
        } else {
            model = this.roleAuthorityService.getBaseMapper().selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public RoleAuthorityVO toVO(RoleAuthority model) {
        RoleAuthorityVO vo = new RoleAuthorityVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
