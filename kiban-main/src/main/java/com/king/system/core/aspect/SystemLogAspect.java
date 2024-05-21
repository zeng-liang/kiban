package com.king.system.core.aspect;

import cn.hutool.core.util.ObjectUtil;
import com.king.common.response.Result;
import com.king.common.utils.IpUtils;
import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.core.auth.jwt.JwtTokenUtil;
import com.king.system.domain.entity.SystemLog;
import com.king.system.domain.service.ISystemLogService;
import com.king.system.domain.service.IUserService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.shiro.web.util.WebUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;

import static com.king.common.constants.BizConstant.UNKNOWN_USER_ID;

/**
 * 系统日志处理
 *
 * @author ZengL
 */
@Aspect
@Configuration
@Slf4j
public class SystemLogAspect {

    private static final String AOP_POINTCUT_EXPRESSION = "execution(* com.king.*.*.*Controller.*(..)))";
    private static final String AOP_POINTCUT_ERROR_EXPRESSION = "execution(* com.king.common.exception.GlobalExceptionHandler.*(..)))";

    @Resource
    private IUserService userService;
    @Resource
    private ISystemLogService systemLogService;

    @Pointcut(AOP_POINTCUT_EXPRESSION)
    public void systemLog() {
    }

    @Pointcut(AOP_POINTCUT_ERROR_EXPRESSION)
    public void errorLog() {
    }

    @Around(value = "systemLog()")
    public Object doAround(ProceedingJoinPoint joinPoint) throws Throwable {
        return this.doSaveLog(joinPoint);
    }

    @Around(value = "errorLog()")
    public Object doErrorAround(ProceedingJoinPoint joinPoint) throws Throwable {
        return this.doSaveLog(joinPoint);
    }

    private Result doSaveLog(ProceedingJoinPoint joinPoint) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        assert attributes != null;
        HttpServletRequest request = attributes.getRequest();
        HttpServletResponse response = attributes.getResponse();
        // 拿到ip地址、请求路径
        String url = request.getMethod() + WebUtils.getPathWithinApplication(request);
        String ip = IpUtils.getIpAddress(request);

        // 从切面织入点处通过反射机制获取织入点处的方法
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        // 获取切入点所在的方法
        Method method = signature.getMethod();
        ApiOperation apiOperation = method.getAnnotation(ApiOperation.class);
        String methodName = "";
        if (apiOperation != null) {
            methodName = apiOperation.value();
        }

        // 记录执行时间
        long startTime = System.currentTimeMillis();
        Result result = (Result) joinPoint.proceed(joinPoint.getArgs());
        if (ObjectUtil.isEmpty(result)) {
            result = new Result(0, "未知", "未知");
        }
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;
        // 插入系统日志表
        SystemLog sysLog = new SystemLog();
        sysLog.setName(methodName);
        sysLog.setUrl(url);
        sysLog.setIp(ip);
        // 获取用户信息
        CurrentUser currentUser = this.getCurrentUser();
        if (ObjectUtils.isEmpty(currentUser)) {
            sysLog.setUserId(UNKNOWN_USER_ID);
            sysLog.setCreateUser(UNKNOWN_USER_ID);
            sysLog.setUpdateUser(UNKNOWN_USER_ID);
        } else {
            sysLog.setUserId(currentUser.getUserId());
            sysLog.setCreateUser(currentUser.getUserId());
            sysLog.setUpdateUser(currentUser.getUserId());
        }
        sysLog.setStatus(result.getCode());
        sysLog.setExecuteTime(totalTime);

        this.systemLogService.save(sysLog);
        return result;
    }

    /**
     * 当前用户获取处理
     *
     * @return 当前用户
     */
    private CurrentUser getCurrentUser() {
        try {
            CurrentUser currentUser = JwtTokenUtil.getCurrentUser();
            if (ObjectUtil.isNotNull(currentUser)) {
                return currentUser;
            }
        } catch (Exception e) {
            log.error("用户信息不存在返回默认值");
        }
        return null;
    }

}
