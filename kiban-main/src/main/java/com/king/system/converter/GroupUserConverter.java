package com.king.system.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.GroupUser;
import com.king.system.domain.service.IGroupUserService;
import com.king.system.dto.GroupUserDTO;
import com.king.system.vo.GroupUserVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户角色转换器
 */
@Component
public class GroupUserConverter extends BaseConverter<GroupUser, GroupUserDTO, GroupUserVO> {
    @Resource
    private IGroupUserService groupUserService;

    @Override
    public GroupUser toModel(GroupUserDTO dto) {
        GroupUser model;
        if (dto.isNew()) {
            model = new GroupUser();
        } else {
            model = this.groupUserService.getBaseMapper().selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public GroupUserVO toVO(GroupUser model) {
        GroupUserVO vo = new GroupUserVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
