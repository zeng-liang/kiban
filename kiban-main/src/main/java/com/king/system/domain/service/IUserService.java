package com.king.system.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.common.model.BasePageCondition;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.entity.User;
import com.king.system.dto.UserRegisterDTO;
import com.king.system.dto.page.UserPageCondition;
import com.king.system.vo.LoginUserVO;
import com.king.system.vo.UserRegisterVO;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.List;


/**
 * 用户
 *
 * @author ZengL
 * @date 2019-04-02 17:26:16
 */
public interface IUserService extends IService<User> {
    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<User> page(UserPageCondition condition);

    /**
     * 根据当前用户获取其资源权限
     *
     * @param request 请求
     * @return 资源权限
     */
    List<Authority> authorityMenus(HttpServletRequest request);

    /**
     * 根据账号获取用户信息
     *
     * @param account 账户
     * @return 用户
     */
    User selectByAccount(String account);

    /**
     * 注册用户
     *
     * @param user 用户
     * @return 用户
     */
    User register(User user);

    /**
     * 删除用户
     *
     * @param userId 用户id
     */
    void delete(Long userId);

    /**
     * 用户添加
     *
     * @param dto dto
     * @return 用户添加信息
     */
    UserRegisterVO addUser(UserRegisterDTO dto);

    /**
     * 用户添加
     *
     * @param id       id
     * @param name     名称
     * @param age      年龄
     * @param pinYin   姓名拼音
     * @param sex      性别
     * @param birth    生日
     * @param account  账户
     * @param password 密码
     * @param nickName 昵称
     * @param email    邮箱
     * @param mobile   手机
     * @param phone    电话
     * @param photo    照片
     * @param address  地址
     * @param idCard   身份证号
     */
    void initUser(Long id, String name, Integer age, String pinYin, String sex, LocalDate birth, String account,
                  String password, String nickName, String email, String mobile, String phone, String photo, String address, String idCard);

    /**
     * 获取当前登录用户
     *
     * @param condition 分页条件
     * @return 用户
     */
    Page<LoginUserVO> getLoginUsers(BasePageCondition condition);

    /**
     * 用户下线
     *
     * @param authorization 当前用户token
     */
    void offline(String authorization);

    /**
     * 根据邮箱获取用户
     *
     * @param email 邮箱
     * @return 用户
     */
    User selectByEmail(String email);

    /**
     * 根据手机号获取用户
     *
     * @param mobile 手机号
     * @return 用户
     */
    User selectByMobile(String mobile);
}
