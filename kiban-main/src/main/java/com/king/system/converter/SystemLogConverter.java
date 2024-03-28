package com.king.system.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.SystemLog;
import com.king.system.domain.service.ISystemLogService;
import com.king.system.domain.service.IUserService;
import com.king.system.dto.SystemLogDTO;
import com.king.system.vo.SystemLogVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户角色转换器
 */
@Component
public class SystemLogConverter extends BaseConverter<SystemLog, SystemLogDTO, SystemLogVO> {
    @Resource
    private ISystemLogService systemLogService;
    @Resource
    private IUserService userService;

    @Override
    public SystemLog toModel(SystemLogDTO dto) {
        SystemLog model;
        if (dto.isNew()) {
            model = new SystemLog();
        } else {
            model = this.systemLogService.getBaseMapper().selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public SystemLogVO toVO(SystemLog model) {
        SystemLogVO vo = new SystemLogVO();
        BeanUtils.copyProperties(model, vo);
        vo.setUserName(this.userService.getById(model.getUserId()).getName());
        return vo;
    }
}
