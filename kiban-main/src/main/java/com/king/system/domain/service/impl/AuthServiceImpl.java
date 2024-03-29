package com.king.system.domain.service.impl;

import com.king.common.constants.RedisConstant;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.utils.RedisUtil;
import com.king.common.utils.ShiroKitUtil;
import com.king.system.converter.UserConverter;
import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.core.auth.jwt.JwtTokenUtil;
import com.king.system.core.properties.AuthProperties;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.entity.RoleAuthority;
import com.king.system.domain.entity.User;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.service.*;
import com.king.system.dto.UserLoginDTO;
import com.king.system.setup.InitCommonAuth;
import com.king.system.vo.SysInfoVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static com.king.common.constants.BizConstant.ALL_PERMISSION_ROLE;

/**
 * 鉴权服务
 *
 * @author ZengL
 */
@Service
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class AuthServiceImpl implements IAuthService {

    @Resource
    private IUserService userService;
    @Resource
    private IAuthorityService authorityService;
    @Resource
    private IRoleService roleService;
    @Resource
    private IUserRoleService userRoleService;
    @Resource
    private IRoleAuthorityService roleAuthorityService;
    @Resource
    private UserConverter userConverter;
    @Resource
    private AuthProperties authProperties;
    @Resource
    private InitCommonAuth initCommonAuth;

    @Override
    public User register(User model) {
        return this.userService.register(model);
    }

    @Override
    public CurrentUser login(UserLoginDTO dto) {
        if (this.authProperties.getShowCaptcha()) {
            this.validateCaptcha(dto.getUserKey(), dto.getCode());
        }
        // 从数据库中取出用户信息
        User user = this.userService.selectByAccount(dto.getAccount());
        // 断言用户存在
        if (ObjectUtils.isEmpty(user) || !user.getPassword().equals(ShiroKitUtil.encrypt(dto.getPassword(), user.getAccount()))) {
            throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }
        return this.getLoginUser(user);
    }

    /**
     * 获取登陆用户
     *
     * @param user 用户
     * @return 登陆用户
     */
    private CurrentUser getLoginUser(User user) {
        CurrentUser currentUser = new CurrentUser();
        // 角色
        List<UserRole> userRoleEntities = this.userRoleService.selectByUserId(user.getId());
        if (CollectionUtils.isNotEmpty(userRoleEntities)) {
            List<Long> roleIds = userRoleEntities.stream().map(UserRole::getRoleId).collect(Collectors.toList());
            currentUser.setRoles(roleIds.stream().map(String::valueOf).collect(Collectors.toList()));
            //每次登陆，会刷新这个用户的角色相关的资源权限
            CompletableFuture.runAsync(() -> this.initCommonAuth.loadRoleAuthority(this.roleService.listByIds(roleIds)));
        }
        // 生成token
        currentUser.setUserId(user.getId());
        currentUser.setUserName(user.getName());
        currentUser.setAccount(user.getAccount());
        currentUser.setAuthorization(JwtTokenUtil.generateToken(currentUser, true));
        return currentUser;
    }

    @Override
    public void logout(HttpServletRequest request) {
        String token = JwtTokenUtil.parseToken(request);
        Subject subject = SecurityUtils.getSubject();
        subject.logout();
        RedisUtil.del(String.format(RedisConstant.LOGIN_INFO, token));
    }

    @Override
    public void validateCaptcha(String userKey, String code) {
        if (StringUtils.isBlank(userKey) || StringUtils.isBlank(code)) {
            throw new KibanException(CommCode.CAPTCHA_IS_INCORRECT);
        }
        String storeCode = RedisUtil.get(String.format(RedisConstant.CAPTCHA_INFO, userKey));
        RedisUtil.del(String.format(RedisConstant.CAPTCHA_INFO, userKey));
        if (ObjectUtils.isEmpty(storeCode) || !storeCode.equals(code)) {
            throw new KibanException(CommCode.CAPTCHA_IS_INCORRECT);
        }
    }

    @Override
    public List<Authority> authorityMenus(HttpServletRequest request) {
        List<Authority> authorities = new ArrayList<>();
        String token = JwtTokenUtil.parseToken(request);
        CurrentUser currentUser = JwtTokenUtil.getJwtTokenUser(token);
        if (CollectionUtils.isNotEmpty(currentUser.getRoles())) {
            if (currentUser.getRoles().contains(ALL_PERMISSION_ROLE)) {
                authorities = this.authorityService.selectMenusByIds(null);
            } else {
                List<Long> roleIds = currentUser.getRoles().stream().map(Long::parseLong).collect(Collectors.toList());
                List<RoleAuthority> roleAuthorities = this.roleAuthorityService.selectByRoleIds(roleIds);
                if (CollectionUtils.isNotEmpty(roleAuthorities)) {
                    List<Long> authorityIds = roleAuthorities.stream().map(RoleAuthority::getAuthorityId).collect(Collectors.toList());
                    authorities = this.authorityService.selectMenusByIds(authorityIds);
                }
            }
        }
        return authorities;
    }

    @Override
    public SysInfoVO getSysInfo() {
        SysInfoVO vo = new SysInfoVO();
        vo.setShowCaptcha(this.authProperties.getShowCaptcha());
        return vo;
    }

}
