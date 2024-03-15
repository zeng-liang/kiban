package com.king.system.core.auth.shiro;

import com.king.common.constants.BizConstant;
import com.king.common.constants.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.utils.RedisUtil;
import com.king.common.utils.UrlUtil;
import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.core.auth.jwt.JwtTokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.authz.UnauthorizedException;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static com.king.common.constants.BizConstant.ALL_PERMISSION_ROLE;
import static com.king.common.constants.BizConstant.AUTHORITIES_INFO;


/**
 * 身份校验核心类
 *
 * @author ZengL
 */
@Slf4j
@Service
public class ShiroRealm extends AuthorizingRealm {

    @Override
    public boolean supports(AuthenticationToken token) {
        // 表示此Realm只支持JWTToken类型
        return token instanceof CurrentUser;
    }

    /**
     * 登陆认证
     * 默认使用此方法进行用户正确与否验证，错误抛出异常即可
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken auth) throws UnauthorizedException {
        String token = auth.getCredentials().toString();
        // 开始认证，要AccessToken认证通过
        String tokenValue = RedisUtil.get(String.format(BizConstant.LOGIN_INFO, token));
        if (StringUtils.isNotBlank(tokenValue) && JwtTokenUtil.verify(tokenValue)) {
            return new SimpleAuthenticationInfo(token, token, this.getName());
        }
        throw new KibanException(CommCode.TOKEN_ERROR);
    }


    /**
     * 此方法调用  hasRole,hasPermission的时候才会进行回调.
     * <p>
     * 权限信息.(授权):
     * 1、如果用户正常退出，缓存自动清空；
     * 2、如果用户非正常退出，缓存自动清空；
     * 3、如果我们修改了用户的权限，而用户不退出系统，修改的权限无法立即生效。
     * （需要手动编程进行实现；放在service进行调用）
     * 在权限修改后调用realm中的方法，realm已经由spring管理，所以从spring中获取realm实例，
     * 调用clearCached方法；
     * :Authorization 是授权访问控制，用于对用户进行的操作授权，证明该用户是否允许进行当前操作，如访问某个链接，某个资源文件等。
     *
     * @param principals 认证
     * @return 授权信息
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        CurrentUser currentUser = JwtTokenUtil.getJwtTokenUser(principals.toString());
        // 解析角色和权限
        List<String> roles = currentUser.getRoles();
        SimpleAuthorizationInfo simpleAuthorizationInfo = new SimpleAuthorizationInfo();
        simpleAuthorizationInfo.addRoles(roles);
        return simpleAuthorizationInfo;
    }


    /**
     * 自定义权限校验
     * 增加超级管理员校验
     *
     * @param principals 认证
     * @param permission 权限
     * @return 结果
     */
    @Override
    public boolean isPermitted(PrincipalCollection principals, String permission) {
        CurrentUser currentUser = JwtTokenUtil.getJwtTokenUser(principals.toString());
        if (!this.hasRoleAuthority(currentUser, permission) && !super.isPermitted(principals, permission)) {
            throw new KibanException(CommCode.USER_NO_PERMISSION);
        }
        return true;
    }

    /**
     * 根据角色判断有没有访问url的权限
     *
     * @param currentUser 当前用户
     * @param permission  url
     * @return 是否有权限
     */
    private boolean hasRoleAuthority(CurrentUser currentUser, String permission) {
        List<String> roles = currentUser.getRoles();
        if (CollectionUtils.isNotEmpty(roles) && roles.contains(ALL_PERMISSION_ROLE)) {
            return true;
        }
        if (CollectionUtils.isEmpty(roles)) {
            return false;
        }
        String pattern = permission.substring(0, permission.lastIndexOf("/") + 1);
        String patternKey = String.format(AUTHORITIES_INFO, pattern);
        Set<String> keys = RedisUtil.keys(patternKey);
        if (CollectionUtils.isNotEmpty(keys)) {
            for (String key : keys) {
                String auth = RedisUtil.get(key);
                List<String> authRoles = Arrays.asList(auth.split(","));
                String replace = key.replace(AUTHORITIES_INFO.substring(0, AUTHORITIES_INFO.indexOf("%s")), "");
                if (UrlUtil.urlMatch(replace, permission) && CollectionUtils.containsAny(roles, authRoles)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 自定义角色校验
     * 增加超级管理员校验
     *
     * @param principals     认证
     * @param roleIdentifier 角色
     * @return 结果
     */
    @Override
    public boolean hasRole(PrincipalCollection principals, String roleIdentifier) {
        CurrentUser currentUser = JwtTokenUtil.getJwtTokenUser(principals.toString());
        // 解析角色
        List<String> roles = currentUser.getRoles();
        if (!roles.contains(ALL_PERMISSION_ROLE) && !super.hasRole(principals, roleIdentifier)) {
            throw new KibanException(CommCode.TOKEN_ERROR);
        }
        return true;
    }

}
