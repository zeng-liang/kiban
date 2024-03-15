package com.king.system.converter;


import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.domain.entity.User;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.mapper.UserMapper;
import com.king.system.domain.service.IUserRoleService;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.transaction.Transactional;
import java.util.List;

/**
 * @author ZengL
 * @since: 2021-12-29 16:55
 * @description: 用户转换
 */
@Component
public class CurrentUserConverter {
    @Resource
    private UserMapper userRepository;
    @Resource
    private IUserRoleService userRoleService;

    @Transactional(rollbackOn = Exception.class)
    public CurrentUser toVO(User model) {
        CurrentUser dto = new CurrentUser();
        dto.setUserId(model.getId());
        User user = this.userRepository.selectById(model.getId());
        List<UserRole> userRoleEntities = this.userRoleService.selectByUserId(user.getId());
        if (ObjectUtils.isNotEmpty(user)) {
            dto.setUserName(user.getAccount());
        }
        return dto;
    }
}
