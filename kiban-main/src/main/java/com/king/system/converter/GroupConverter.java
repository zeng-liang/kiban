package com.king.system.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.Group;
import com.king.system.domain.service.IGroupService;
import com.king.system.dto.GroupDTO;
import com.king.system.vo.GroupVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户组转换器
 */
@Component
public class GroupConverter extends BaseConverter<Group, GroupDTO, GroupVO> {
    @Resource
    private IGroupService groupService;

    @Override
    public Group toModel(GroupDTO dto) {
        Group model;
        if (dto.isNew()) {
            model = new Group();
        } else {
            model = this.groupService.getBaseMapper().selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public GroupVO toVO(Group model) {
        GroupVO vo = new GroupVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
