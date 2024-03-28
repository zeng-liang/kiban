package com.king.system.core.auth.filter;

import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.king.common.constants.RedisConstant;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.utils.RedisUtil;
import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.core.auth.jwt.JwtTokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.authc.BasicHttpAuthenticationFilter;
import org.apache.shiro.web.util.WebUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 代码的执行流程preHandle->isAccessAllowed->isLoginAttempt->executeLogin
 *
 * @author ZengL
 */
@Component
@Slf4j
public class JwtAuthFilter extends BasicHttpAuthenticationFilter {

    /**
     * 判断用户是否想要登入
     * 检测header里面是否包含token即可
     */
    @Override
    protected boolean isLoginAttempt(ServletRequest request, ServletResponse response) {
        String jwtToken = JwtTokenUtil.parseToken(request);
        return StringUtils.isNotEmpty(jwtToken);
    }

    @Override
    protected boolean executeLogin(ServletRequest request, ServletResponse response) {
        String accessToken = JwtTokenUtil.parseToken(request);
        CurrentUser currentUser = JwtTokenUtil.getJwtTokenUser(accessToken);
        // 提交给realm进行登入，如果错误他会抛出异常并被捕获
        this.getSubject(request, response).login(currentUser);
        // 如果没有抛出异常则代表登入成功，返回true
        return true;
    }

    /**
     * 这里我们详细说明下为什么最终返回的都是true，即允许访问 例如我们提供一个地址 GET /article 登入用户和游客看到的内容是不同的
     * 如果在这里返回了false，请求会被直接拦截，用户看不到任何东西 所以我们在这里返回true，Controller中可以通过
     * subject.isAuthenticated() 来判断用户是否登入
     * 如果有些资源只有登入用户才能访问，我们只需要在方法上面加上 @RequiresAuthentication 注解即可
     * 但是这样做有一个缺点，就是不能够对GET,POST等请求进行分别过滤鉴权(因为我们重写了官方的方法)，但实际上对应用影响不大
     */
    @Override
    protected boolean isAccessAllowed(ServletRequest request, ServletResponse response, Object mappedValue) {
        // 查看当前Header中是否携带Authorization属性(Token)，有的话就进行登录认证授权
        HttpServletRequest httpRequest = WebUtils.toHttp(request);
        if (this.isLoginAttempt(request, response)) {
            try {
                // 进行Shiro的登录Realm
                this.executeLogin(request, response);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
                // 获取应用异常(该Cause是导致抛出此throwable(异常)的throwable(异常))
                Throwable throwable = e.getCause();
                if (throwable instanceof SignatureVerificationException) {
                    // 该异常为JWT的AccessToken认证失败(Token或者密钥不正确)
                    throw new KibanException(CommCode.TOKEN_ERROR);
                } else if (throwable instanceof TokenExpiredException) {
                    // 该异常为JWT的AccessToken已过期，判断RefreshToken未过期就进行AccessToken刷新
                    String jwtToken = JwtTokenUtil.parseToken(request);
                    if (RedisUtil.existAny(String.format(RedisConstant.LOGIN_INFO, jwtToken))) {
                        log.error("Token自动续期");
                        JwtTokenUtil.reNewToken(jwtToken);
                        // 进行Shiro的登录Realm
                        this.executeLogin(request, response);
                    } else {
                        // Token认证失败直
                        throw new KibanException(CommCode.USER_LOGIN_TOKEN_TIMEOUT);
                    }
                } else if (throwable instanceof KibanException) {
                    throw new KibanException(((KibanException) throwable).getErrorCode(), ((KibanException) throwable).getErrorName(), ((KibanException) throwable).getErrorMsg());
                } else {
                    // 应用异常不为空
                    if (throwable != null) {
                        // 获取应用异常msg
                        throw new KibanException(CommCode.UNKNOWN);
                    }
                }
            }
        } else {
            // 没有携带Token
            log.info("当前请求 {} Authorization属性(Token)为空 请求类型 {}", httpRequest.getRequestURI(), httpRequest.getMethod());
            throw new KibanException(CommCode.USER_LOGIN_TOKEN_EMPTY);
        }
        //url鉴权
        Subject subject = this.getSubject(request, response);
        //subject.isPermitted返回false表示未授权 true已授权 会去调用ream中的授权 这里控制的方法级别 /GET/sysUser/**
        //如果访问的url没有被授权则会拒绝访问，走访问拒绝的处理逻辑onAccessDenied，有则放行
        return subject.isPermitted(httpRequest.getMethod() + this.getPathWithinApplication(request));

    }

    @Override
    protected boolean preHandle(ServletRequest request, ServletResponse response) throws Exception {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;
        httpServletResponse.setHeader("Access-control-Allow-Origin", httpServletRequest.getHeader("Origin"));
        httpServletResponse.setHeader("Access-Control-Allow-Methods", "GET,POST,OPTIONS,PUT,DELETE");
        httpServletResponse.setHeader("Access-Control-Allow-Headers", httpServletRequest.getHeader("Access-Control-Request-Headers"));
        // 跨域时会首先发送一个option请求，这里我们给option请求直接返回正常状态
        if (httpServletRequest.getMethod().equals(RequestMethod.OPTIONS.name())) {
            httpServletResponse.setStatus(HttpStatus.OK.value());
            return false;
        }
        return super.preHandle(request, response);
    }

}
