package com.king.system.core.auth.jwt;

import com.alibaba.fastjson.JSON;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.king.common.constants.RedisConstant;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.utils.Base64Util;
import com.king.common.utils.RedisUtil;
import com.king.system.core.properties.AuthProperties;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.SecurityUtils;

import javax.annotation.PostConstruct;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.Map;

/**
 * jwt 工具类
 *
 * @author ZengL
 */
@Slf4j
public class JwtTokenUtil {

    /**
     * token中存放额外信息的key，公共信息
     */
    public static final String EXTRA_DATA_KEY = "ext";
    /**
     * token放的请求头的位置
     */
    public static String header;
    /**
     * 过期时间s
     */
    private static Long accessTokenExpireTime;
    /**
     * 刷新Token过期时间
     */
    private static Long refreshTokenExpireTime;
    /**
     * JWT认证加密私钥(Base64加密)
     */
    private static String encryptJWTKey;

    private final AuthProperties authProperties;

    @PostConstruct
    public void init() {
        header = this.authProperties.getJwt().getHeader();
        encryptJWTKey = this.authProperties.getJwt().getEncryptJWTKey();
        accessTokenExpireTime = this.authProperties.getJwt().getAccessTokenExpireTime();
        refreshTokenExpireTime = this.authProperties.getJwt().getRefreshTokenExpireTime();
    }

    public JwtTokenUtil(AuthProperties authProperties) {
        this.authProperties = authProperties;
    }

    /**
     * 获取当前用户信息
     *
     * @return 当前用户信息
     */
    public static CurrentUser getCurrentUser() {
        Object principal = SecurityUtils.getSubject().getPrincipal();
        if (principal == null) {
            return null;
        }
        String accessToken = principal.toString();
        return getJwtTokenUser(accessToken);
    }

    /**
     * 获取当前用户的token
     *
     * @return 当前用户token
     */
    public static String getCurrentToken() {
        Object principal = SecurityUtils.getSubject().getPrincipal();
        if (principal == null) {
            return null;
        }
        return principal.toString();
    }

    /**
     * 校验token是否正确
     *
     * @param token Token
     * @return boolean 是否正确
     */
    public static boolean verify(String token) {
        try {
            // 帐号加JWT私钥解密
            String secret = getSubject(token) + Base64Util.decode(encryptJWTKey);
            Algorithm algorithm = Algorithm.HMAC256(secret);
            JWTVerifier verifier = JWT.require(algorithm).build();
            verifier.verify(token);
            return true;
        } catch (UnsupportedEncodingException e) {
            log.error("JWTToken认证解密出现UnsupportedEncodingException异常:{}", e.getMessage());
            throw new KibanException(CommCode.TOKEN_ERROR);
        } catch (TokenExpiredException e) {
            throw new TokenExpiredException("JWTToken过期");
        }
    }

    /**
     * 获得Token中的subject，即userId
     *
     * @param token token
     * @return java.lang.String
     */
    public static String getSubject(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            // 只能输出String类型，如果是其他类型返回null
            return jwt.getSubject();
        } catch (JWTDecodeException e) {
            log.error("解密Token中的公共信息出现JWTDecodeException异常:{}", e.getMessage());
            throw new KibanException(CommCode.TOKEN_ERROR);
        }
    }

    /**
     * 生成Token
     *
     * @param currentUser jwtClaim
     * @param isNew       是否是登陆创建的
     * @return 返回加密的Token
     */
    public static String generateToken(CurrentUser currentUser, boolean isNew) {
        try {
            // 帐号加JWT私钥加密
            String secret = currentUser.getUserId() + Base64Util.decode(encryptJWTKey);
            // 此处过期时间是以毫秒为单位
            Date expiryDate = new Date(System.currentTimeMillis() + accessTokenExpireTime * 1000);
            String token = JWT.create()
                    .withSubject(String.valueOf(currentUser.getUserId()))
                    .withIssuedAt(new Date())
                    .withExpiresAt(expiryDate)
                    .withClaim(EXTRA_DATA_KEY, JSON.toJSONString(currentUser))
                    .sign(Algorithm.HMAC256(secret));
            if (isNew) {
                // 设置到redis缓存,key和value均为token,过期时间设置为 过期时间 + 续期时间
                RedisUtil.set(String.format(RedisConstant.LOGIN_INFO, token), token, accessTokenExpireTime + refreshTokenExpireTime);
            }
            return token;
        } catch (UnsupportedEncodingException e) {
            log.error("JWTToken加密出现UnsupportedEncodingException异常:{}", e.getMessage());
            throw new KibanException(CommCode.TOKEN_ERROR);
        }
    }

    /**
     * 刷新token
     *
     * @param token token
     * @return java.lang.String 返回加密的Token
     */
    public static String refreshToken(String token) {
        // 获取token的属性
        CurrentUser currentUser = getJwtTokenUser(token);
        currentUser.setAuthorization("");
        // 重新生成token
        return generateToken(currentUser, false);
    }

    /**
     * 获取token中的 JwtTokenClaim
     *
     * @param token token
     * @return JwtTokenClaim
     */
    public static CurrentUser getJwtTokenUser(String token) {
        String extraDate = validateToken(token);
        CurrentUser currentUser = JSON.parseObject(extraDate, CurrentUser.class);
        currentUser.setAuthorization(token);
        return currentUser;
    }

    /**
     * 续期token
     *
     * @param oldToken token
     * @return java.lang.String 返回加密的Token
     */
    public static Boolean reNewToken(String oldToken) {
        // 重新生成token
        String refreshToken = refreshToken(oldToken);
        // 续期原token的过期时间，并更新value为新token
        RedisUtil.set(String.format(RedisConstant.LOGIN_INFO, oldToken), refreshToken, accessTokenExpireTime + refreshTokenExpireTime);
        return Boolean.TRUE;
    }

    /**
     * 解析token
     * 支持  ServletRequest  HttpServletRequest String 的类型解析
     *
     * @param req 请求类型
     * @return 参数
     */
    public static String parseToken(Object req) {
        String tokenValue;
        if (req instanceof ServletRequest) {
            HttpServletRequest request = (HttpServletRequest) req;
            tokenValue = request.getHeader(header);
        } else if (req instanceof String) {
            tokenValue = req.toString();
        } else {
            throw new KibanException(CommCode.DATA_IS_WRONG);
        }
        if (StringUtils.isBlank(tokenValue)) {
            throw new KibanException(CommCode.USER_NOT_LOGIN);
        }
        return tokenValue;
    }

    /**
     * 获取token的公共参数
     *
     * @param token 请求token
     * @return 公共参数
     */
    public static String validateToken(String token) {
        try {
            DecodedJWT jwt = JWT.decode(token);
            // 只能输出String类型，如果是其他类型返回null
            Map<String, Claim> claims = jwt.getClaims();
            return claims.get(EXTRA_DATA_KEY).asString();
        } catch (JWTDecodeException e) {
            log.error("解密Token中的公共信息出现JWTDecodeException异常:{}", e.getMessage());
            throw new KibanException(CommCode.TOKEN_ERROR);
        }
    }

}