package com.king.system.domain.service;


import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.domain.entity.User;
import com.king.system.dto.LoginCaptchaDTO;
import com.king.system.dto.UserLoginDTO;
import com.king.system.vo.SysInfoVO;
import com.king.system.vo.UserInfoVO;

import javax.servlet.http.HttpServletRequest;

/**
 * @author ZengL
 */
public interface IAuthService {
    /**
     * 注册用户
     *
     * @param dto 用户
     * @return 注册的用户
     */
    User register(User dto);

    /**
     * 登陆
     *
     * @param dto 登陆参数
     * @return 登陆结果
     */
    CurrentUser login(UserLoginDTO dto);

    /**
     * 登出
     *
     * @param request request
     */
    void logout(HttpServletRequest request);

    /**
     * 校验验证码
     *
     * @param userKey userKey
     * @param code    code
     */
    void validateCaptcha(String userKey, String code);

    /**
     * 获取系统信息
     *
     * @return 系统信息
     */
    SysInfoVO getSysInfo();

    /**
     * 登陆验证码获取
     *
     * @param dto 请求参数
     */
    void loginCaptcha(LoginCaptchaDTO dto);

    /**
     * 账号校验 用户账户或邮箱或手机号
     *
     * @param dto 参数
     * @return 校验结果
     */
    Boolean accountCheck(LoginCaptchaDTO dto);

    /**
     * 根据token获取用户信息
     *
     * @param token token
     * @return 当前用户信息
     */
    UserInfoVO userInfo(String token);
}
