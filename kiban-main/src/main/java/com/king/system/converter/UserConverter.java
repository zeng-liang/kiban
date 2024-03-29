package com.king.system.converter;


import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.system.domain.entity.User;
import com.king.system.domain.mapper.UserMapper;
import com.king.system.dto.UserDTO;
import com.king.system.vo.LoginUserVO;
import com.king.system.vo.UserVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ZengL
 * @since: 2021-12-29 16:55
 * @description:
 */
@Component
public class UserConverter extends BaseConverter<User, UserDTO, UserVO> {
    @Resource
    private UserMapper userMapper;

    @Override
    public User toModel(UserDTO dto) {
        User model;
        if (dto.isNew()) {
            model = new User();
        } else {
            model = this.userMapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public UserVO toVO(User model) {
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }

    public LoginUserVO toLoginUserVO(User model) {
        LoginUserVO vo = new LoginUserVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }

    /**
     * Model列表转换到VO列表
     */
    public final List<LoginUserVO> toListLoginUserVO(final List<User> modelList) {
        if (CollectionUtils.isEmpty(modelList)) {
            return Collections.emptyList();
        }
        return modelList.stream().map(this::toLoginUserVO).collect(Collectors.toList());
    }
}
