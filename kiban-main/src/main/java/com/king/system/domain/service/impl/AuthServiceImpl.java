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
import com.king.system.domain.entity.User;
import com.king.system.domain.entity.UserRole;
import com.king.system.domain.service.*;
import com.king.system.dto.LoginCaptchaDTO;
import com.king.system.dto.UserLoginDTO;
import com.king.system.setup.InitCommonSystem;
import com.king.system.vo.SysInfoVO;
import com.king.system.vo.UserInfoVO;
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
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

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
    private InitCommonSystem initCommonSystem;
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
            CompletableFuture.runAsync(() -> this.initCommonSystem.loadRoleAuthority(this.roleService.listByIds(roleIds)));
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
    public Boolean accountCheck(LoginCaptchaDTO dto) {
        switch (dto.getLoginType()) {
            case LoginTypeConstant.ACCOUNT:
                User byAccount = this.userService.selectByAccount(dto.getAccount());
                return !ObjectUtil.isNotNull(byAccount);
            case LoginTypeConstant.EMAIL:
                User byEmail = this.userService.selectByEmail(dto.getAccount());
                return !ObjectUtil.isNotNull(byEmail);
            case LoginTypeConstant.MOBILE:
                User byMobile = this.userService.selectByMobile(dto.getAccount());
                return !ObjectUtil.isNotNull(byMobile);
            default:
                throw new KibanException(CommCode.DATA_IS_WRONG);
        }
    }

    @Override
    public UserInfoVO userInfo(String token) {
        CurrentUser currentUser = JwtTokenUtil.getJwtTokenUser(token);
        UserInfoVO userInfoVO = new UserInfoVO();
        userInfoVO.setUserId(currentUser.getUserId());
        userInfoVO.setUserName(currentUser.getUserName());
        userInfoVO.setAccount(currentUser.getAccount());
        userInfoVO.setRoles(currentUser.getRoles());
        List<Authority> authorities = this.userService.authorityMenus(userInfoVO.getRoles());
        List<String> menusUrls = authorities.stream()
                .map(item -> item.getType() + item.getUrl()).collect(Collectors.toList());
        userInfoVO.setMenus(menusUrls);
        userInfoVO.setAvatar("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");
        return userInfoVO;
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
