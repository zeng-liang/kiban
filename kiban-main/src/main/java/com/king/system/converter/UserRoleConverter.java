package com.king.system.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.service.IUserRoleService;
import com.king.system.dto.UserRoleDTO;
import com.king.system.vo.UserRoleVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户角色转换器
 */
@Component
public class UserRoleConverter extends BaseConverter<UserRole, UserRoleDTO, UserRoleVO> {
    @Resource
    private IUserRoleService userRoleService;

    @Override
    public UserRole toModel(UserRoleDTO dto) {
        UserRole model;
        if (dto.isNew()) {
            model = new UserRole();
        } else {
            model = this.userRoleService.getBaseMapper().selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public UserRoleVO toVO(UserRole model) {
        UserRoleVO vo = new UserRoleVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
