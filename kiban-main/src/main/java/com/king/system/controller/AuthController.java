package com.king.system.controller;

import com.king.common.constants.RedisConstant;
import com.king.common.response.Result;
import com.king.common.utils.RedisUtil;
import com.king.system.converter.AuthorityConverter;
import com.king.system.converter.UserConverter;
import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.entity.User;
import com.king.system.domain.service.IAuthService;
import com.king.system.dto.LoginCaptchaDTO;
import com.king.system.dto.UserDTO;
import com.king.system.dto.UserLoginDTO;
import com.king.system.vo.AuthorityMenuVO;
import com.king.system.vo.CaptchaVO;
import com.king.system.vo.SysInfoVO;
import com.king.system.vo.UserVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.king.common.utils.CaptchaUtil.generateCaptchaImageCaptchaCode;
import static com.king.common.utils.CaptchaUtil.getStringAndNumberCaptchaCode;

/**
 * @author ZengL
 */
@RestController
@Api(tags = "登陆鉴权页面")
@RequestMapping("auth")
public class AuthController {

    @Resource
    private IAuthService authService;
    @Resource
    private UserConverter userConverter;
    @Resource
    private AuthorityConverter authorityConverter;

    @PostMapping("login")
    @ApiOperation(value = "登陆鉴权-用户登陆", notes = "登陆成功返回token,测试管理员账号:admin,123456")
    public Result<CurrentUser> login(@Valid @RequestBody UserLoginDTO dto) {
        CurrentUser currentUser = this.authService.login(dto);
        return Result.build(currentUser);
    }

    @GetMapping("logout")
    @ApiOperation("登陆鉴权-登出")
    public Result<String> logout(HttpServletRequest request) {
        this.authService.logout(request);
        return Result.build("登出成功");
    }

    @PostMapping("register")
    @ApiOperation("登陆鉴权-用户自己注册")
    public Result<UserVO> register(@Valid @RequestBody UserDTO dto) {
        User model = this.userConverter.toModel(dto);
        model = this.authService.register(model);
        return Result.build(this.userConverter.toVO(model));
    }

    @GetMapping("sys-info")
    @ApiOperation("登陆鉴权-获取系统信息")
    public Result<SysInfoVO> sysInfo() {
        SysInfoVO vo = this.authService.getSysInfo();
        return Result.build(vo);
    }

    @GetMapping("captcha-fetch")
    @ApiOperation("登陆鉴权-获取验证码")
    public Result<CaptchaVO> captchaFetch() {
        String code = getStringAndNumberCaptchaCode();
        String image = generateCaptchaImageCaptchaCode(code, null, null);
        String userKey = UUID.randomUUID().toString();
        CaptchaVO captchaVO = new CaptchaVO();
        captchaVO.setCode(code);
        captchaVO.setUserKey(UUID.randomUUID().toString());
        captchaVO.setCaptchaImg(image);
        //最多保留1分钟
        RedisUtil.set(String.format(RedisConstant.CAPTCHA_INFO, captchaVO.getUserKey()), code, 60);
        return Result.build(captchaVO);
    }

    @GetMapping("login-captcha")
    @ApiOperation("登陆鉴权-获取登陆验证码密码")
    public Result<Void> loginCaptcha(@Valid LoginCaptchaDTO dto) {
        this.authService.loginCaptcha(dto);
        return Result.build();
    }

    @GetMapping("authority-menus")
    @ApiOperation("登陆鉴权-获取用户菜单")
    public Result<List<AuthorityMenuVO>> authorityMenus(HttpServletRequest request) {
        List<Authority> authorityList = this.authService.authorityMenus(request);
        List<AuthorityMenuVO> authorityMenuVOList = this.authorityConverter.toListAuthorityMenu(authorityList);
        List<AuthorityMenuVO> menus = AuthorityMenuVO.getMenus(authorityMenuVOList).stream().distinct().collect(Collectors.toList());
        return Result.build(menus);
    }

    @GetMapping("account-check")
    @ApiOperation("登陆鉴权-账号校验唯一性")
    public Result<Void> accountCheck(@Valid LoginCaptchaDTO dto) {
        this.authService.accountCheck(dto);
        return Result.build();
    }

}
