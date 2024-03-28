package com.king.system.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.Role;
import com.king.system.domain.service.IRoleService;
import com.king.system.dto.RoleDTO;
import com.king.system.vo.RoleVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 资源权限转换器
 */
@Component
public class RoleConverter extends BaseConverter<Role, RoleDTO, RoleVO> {
    @Resource
    private IRoleService roleService;

    @Override
    public Role toModel(RoleDTO dto) {
        Role model;
        if (dto.isNew()) {
            model = new Role();
        } else {
            model = this.roleService.getBaseMapper().selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public RoleVO toVO(Role model) {
        RoleVO vo = new RoleVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
