package com.king.system.domain.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.king.common.constants.LoginTypeConstant;
import com.king.common.constants.NoticeConstant;
import com.king.common.constants.RedisConstant;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.utils.CaptchaUtil;
import com.king.common.utils.RedisUtil;
import com.king.common.utils.ShiroKitUtil;
import com.king.notice.EmailService;
import com.king.system.converter.UserConverter;
import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.core.auth.jwt.JwtTokenUtil;
import com.king.system.core.properties.AuthProperties;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.entity.RoleAuthority;
import com.king.system.domain.entity.User;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.service.*;
import com.king.system.dto.LoginCaptchaDTO;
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
    @Resource
    private EmailService emailService;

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
        switch (dto.getLoginType()) {
            case LoginTypeConstant.ACCOUNT_PASSWORD:
                return this.accountPasswordLogin(dto);
            case LoginTypeConstant.EMAIL_PASSWORD:
                return this.emailPasswordLogin(dto);
            case LoginTypeConstant.MOBILE_PASSWORD:
                return this.mobilePasswordLogin(dto);
            case LoginTypeConstant.EMAIL_CAPTCHA:
                return this.emailCaptchaLogin(dto);
            case LoginTypeConstant.MOBILE_CAPTCHA:
                return this.mobileCaptchaLogin(dto);
            default:
                throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }
    }

    /**
     * 手机号验证码登陆
     *
     * @param dto 参数
     * @return 登录信息
     */
    private CurrentUser mobileCaptchaLogin(UserLoginDTO dto) {
        String mobileKey = String.format(RedisConstant.LOGIN_MOBILE_CAPTCHA, dto.getAccount());
        String mobileCaptcha = RedisUtil.get(mobileKey);
        if (StringUtils.isBlank(mobileCaptcha) || !dto.getPassword().equals(mobileCaptcha)) {
            throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }
        RedisUtil.del(String.format(RedisConstant.LOGIN_EMAIL_CAPTCHA, mobileCaptcha));
        User user = this.userService.selectByAccount(dto.getAccount());
        // 断言用户存在
        if (ObjectUtils.isEmpty(user)) {
            throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }
        return this.getLoginUser(user);
    }

    /**
     * 邮箱验证码登陆
     *
     * @param dto 参数
     * @return 登录信息
     */
    private CurrentUser emailCaptchaLogin(UserLoginDTO dto) {
        String emailKey = String.format(RedisConstant.LOGIN_EMAIL_CAPTCHA, dto.getAccount());
        String emailCaptcha = RedisUtil.get(emailKey);
        if (StringUtils.isBlank(emailCaptcha) || !dto.getPassword().equals(emailCaptcha)) {
            throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }
        RedisUtil.del(String.format(RedisConstant.LOGIN_EMAIL_CAPTCHA, emailKey));
        User user = this.userService.selectByEmail(dto.getAccount());
        // 断言用户存在
        if (ObjectUtils.isEmpty(user)) {
            throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }
        return this.getLoginUser(user);
    }

    /**
     * 手机号密码登陆
     *
     * @param dto 参数
     * @return 登录信息
     */
    private CurrentUser mobilePasswordLogin(UserLoginDTO dto) {
        User user = this.userService.selectByMobile(dto.getAccount());
        // 断言用户存在
        if (ObjectUtils.isEmpty(user) || !user.getPassword().equals(ShiroKitUtil.encrypt(dto.getPassword(), user.getAccount()))) {
            throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }
        return this.getLoginUser(user);
    }

    /**
     * 邮箱密码登陆
     *
     * @param dto 参数
     * @return 登录信息
     */
    private CurrentUser emailPasswordLogin(UserLoginDTO dto) {
        User user = this.userService.selectByEmail(dto.getAccount());
        // 断言用户存在
        if (ObjectUtils.isEmpty(user) || !user.getPassword().equals(ShiroKitUtil.encrypt(dto.getPassword(), user.getAccount()))) {
            throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }
        return this.getLoginUser(user);
    }

    /**
     * 账号密码登陆
     *
     * @param dto 参数
     * @return 登录信息
     */
    private CurrentUser accountPasswordLogin(UserLoginDTO dto) {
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

    @Override
    public void loginCaptcha(LoginCaptchaDTO dto) {
        switch (dto.getLoginType()) {
            case LoginTypeConstant.EMAIL_CAPTCHA:
                this.getEmailCaptcha(dto);
                break;
            case LoginTypeConstant.MOBILE_CAPTCHA:
                this.getMobileCaptcha(dto);
                break;
            default:
                throw new KibanException(CommCode.USER_LOGIN_ERROR);
        }

    }

    @Override
    public void accountCheck(LoginCaptchaDTO dto) {
        switch (dto.getLoginType()) {
            case LoginTypeConstant.ACCOUNT:
                User byAccount = this.userService.selectByAccount(dto.getAccount());
                if (ObjectUtil.isNotNull(byAccount)) {
                    throw new KibanException(CommCode.USER_EXISTED);
                }
                break;
            case LoginTypeConstant.EMAIL:
                User byEmail = this.userService.selectByEmail(dto.getAccount());
                if (ObjectUtil.isNotNull(byEmail)) {
                    throw new KibanException(CommCode.EMAIL_EXISTED);
                }
                break;
            case LoginTypeConstant.MOBILE:
                User byMobile = this.userService.selectByMobile(dto.getAccount());
                if (ObjectUtil.isNotNull(byMobile)) {
                    throw new KibanException(CommCode.EMAIL_EXISTED);
                }
                break;
            default:
                throw new KibanException(CommCode.DATA_IS_WRONG);
        }
    }

    /**
     * 获取手机号验证码
     *
     * @param dto 参数
     */
    private void getMobileCaptcha(LoginCaptchaDTO dto) {
        String code = CaptchaUtil.getNumberCaptchaCode();
        // todo
        //最多保留1分钟
        RedisUtil.set(String.format(RedisConstant.LOGIN_MOBILE_CAPTCHA, dto.getAccount()), code, 60);
    }

    /**
     * 获取邮箱验证码
     *
     * @param dto 参数
     */
    private void getEmailCaptcha(LoginCaptchaDTO dto) {
        String code = CaptchaUtil.getNumberCaptchaCode();
        this.emailService.sendSimpleMail(dto.getAccount(), NoticeConstant.EMAIL_CAPTCHA_TITLE, code);
        //最多保留1分钟
        RedisUtil.set(String.format(RedisConstant.LOGIN_EMAIL_CAPTCHA, dto.getAccount()), code, 60);
    }

}
