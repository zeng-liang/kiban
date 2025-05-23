package com.king.system.domain.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.RedisConstant;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.exception.KibanException;
import com.king.common.model.BasePageCondition;
import com.king.common.response.PageUtilPlus;
import com.king.common.utils.PageUtil;
import com.king.common.utils.Pinyin4jUtil;
import com.king.common.utils.RedisUtil;
import com.king.common.utils.ShiroKitUtil;
import com.king.system.converter.GroupConverter;
import com.king.system.converter.RoleConverter;
import com.king.system.converter.UserConverter;
import com.king.system.core.auth.jwt.JwtTokenUtil;
import com.king.system.domain.entity.*;
import com.king.system.domain.mapper.UserMapper;
import com.king.system.domain.service.*;
import com.king.system.dto.GroupDTO;
import com.king.system.dto.RoleDTO;
import com.king.system.dto.UserRegisterDTO;
import com.king.system.dto.page.UserPageCondition;
import com.king.system.vo.GroupVO;
import com.king.system.vo.LoginUserVO;
import com.king.system.vo.RoleVO;
import com.king.system.vo.UserRegisterVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import static com.king.common.constants.BizConstant.*;
import static com.king.common.constants.enums.CommCode.*;

/**
 * 用户处理业务层
 *
 * @author ZengL
 * @date 2019-04-02 17:26:16
 */
@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Resource
    private UserConverter userConverter;
    @Resource
    private IUserRoleService userRoleService;
    @Resource
    private IGroupUserService groupUserService;
    @Resource
    private IRoleService roleService;
    @Resource
    private IGroupService groupService;
    @Resource
    private RoleConverter roleConverter;
    @Resource
    private GroupConverter groupConverter;
    @Resource
    private IAuthorityService authorityService;
    @Resource
    private IRoleAuthorityService roleAuthorityService;

    @Override
    public Page<User> page(UserPageCondition condition) {
        Page<User> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), User.class);
        queryWrapper.eq(User::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        if (StringUtils.isNotBlank(condition.getUserName())) {
            queryWrapper.like(User::getName, condition.getUserName());
        }
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public List<Authority> authorityMenus(List<String> roles) {
        List<Authority> authorities = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(roles)) {
            if (roles.contains(ALL_PERMISSION_ROLE)) {
                authorities = this.authorityService.selectMenusByIds(null);
            } else {
                List<Long> roleIds = roles.stream().map(Long::parseLong).collect(Collectors.toList());
                List<RoleAuthority> roleAuthorities = this.roleAuthorityService.selectByRoleIds(roleIds);
                if (CollectionUtils.isNotEmpty(roleAuthorities)) {
                    List<Long> authorityIds = roleAuthorities.stream().map(RoleAuthority::getAuthorityId).collect(Collectors.toList());
                    authorities = this.authorityService.selectMenusByIds(authorityIds);
                }
            }
        }
        return authorities;
    }

    /**
     * 根据账号获取用户
     *
     * @param account 账户
     * @return 用户
     */
    @Override
    public User selectByAccount(String account) {
        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.orderByDesc(User::getUpdateTime);
        lambdaQueryWrapper.eq(User::getAccount, account);
        lambdaQueryWrapper.eq(User::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        lambdaQueryWrapper.last("limit 1");
        return this.baseMapper.selectOne(lambdaQueryWrapper);
    }

    /**
     * 保存用户
     *
     * @return 用户
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public User register(User model) {
        // 保存用户信息
        this.setUser(model);
        // 设置默认的 角色
        UserRole userRole = new UserRole();
        userRole.setUserId(model.getId());
        userRole.setRoleId(REGULAR_USERS_ROLE);
        this.userRoleService.save(userRole);
        // 设置默认的 用户组
        GroupUser groupUser = new GroupUser();
        groupUser.setUserId(model.getId());
        groupUser.setGroupId(REGULAR_USERS_GROUP);
        this.groupUserService.save(groupUser);
        return model;
    }

    /**
     * 删除用户
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        // 删除用户
        this.baseMapper.deleteById(id);
        // 删除用户角色
        this.userRoleService.deleteByUserId(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserRegisterVO addUser(UserRegisterDTO dto) {
        UserRegisterVO userRegisterVO = new UserRegisterVO();
        User user = this.userConverter.toModel(dto.getUserDTO());
        // 保存用户信息
        this.setUser(user);
        // 设置 角色
        this.setUserRole(dto, userRegisterVO, user);
        // 设置 用户组
        this.setGroupUser(dto, userRegisterVO, user);
        return userRegisterVO;
    }

    @Override
    public void initUser(Long id, String name, Integer age, String pinYin, String sex, LocalDate birth,
                         String account, String password, String nickName, String email, String mobile, String phone,
                         String photo, String address, String idCard) {
        if (ObjectUtil.isNull(id) || this.getById(id) == null) {
            User model = new User();
            if (ObjectUtil.isNotNull(id)) {
                model.setId(id);
            }
            model.setCreateUser(1L);
            model.setUpdateUser(1L);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            model.setDelFlag(DataStatusEnum.NO_DELETE_FLAG.getValue());

            model.setName(name);
            model.setAge(age);
            model.setPinYin(pinYin);
            model.setSex(sex);
            model.setBirth(birth);
            model.setAccount(account);
            model.setNickName(nickName);
            model.setEmail(email);
            model.setMobile(mobile);
            model.setPhone(phone);
            model.setPhoto(photo);
            model.setAddress(address);
            model.setIdCard(idCard);
            model.setPassword(ShiroKitUtil.encrypt(password, account));
            this.save(model);
        }
    }

    @Override
    public Page<LoginUserVO> getLoginUsers(BasePageCondition condition) {
        List<Long> userIds = new ArrayList<>();
        Map<String, String> authorizations = new HashMap<>(16);
        Set<String> loginKeys = RedisUtil.keys(RedisConstant.LOGIN_INFO.substring(0, RedisConstant.LOGIN_INFO.indexOf("%s")));
        for (String loginKey : loginKeys) {
            String token = loginKey.substring(RedisConstant.LOGIN_INFO.indexOf("%s"));
            String id = JwtTokenUtil.getSubject(token);
            userIds.add(Long.parseLong(id));
            authorizations.put(id, token);
        }
        List<User> users = this.listByIds(userIds);
        List<LoginUserVO> userVOList = this.userConverter.toListLoginUserVO(users);
        userVOList.forEach(loginUser -> loginUser.setAuthorization(authorizations.get(String.valueOf(loginUser.getId()))));
        return PageUtil.getPages(condition.getPageNum(), condition.getPageSize(), userVOList);
    }

    @Override
    public void offline(String authorization) {
        if (StringUtils.isBlank(authorization)) {
            throw new KibanException(PARAM_IS_BLANK);
        }
        if (authorization.equals(JwtTokenUtil.getCurrentToken())) {
            throw new KibanException(CAN_NOT_OFFLINE_YOURSELF);
        }
        String key = String.format(RedisConstant.LOGIN_INFO, authorization);
        RedisUtil.del(key);
    }

    @Override
    public User selectByEmail(String email) {
        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.orderByDesc(User::getUpdateTime);
        lambdaQueryWrapper.eq(User::getEmail, email);
        lambdaQueryWrapper.eq(User::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        lambdaQueryWrapper.last("limit 1");
        return this.baseMapper.selectOne(lambdaQueryWrapper);

    }

    @Override
    public User selectByMobile(String mobile) {
        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.orderByDesc(User::getUpdateTime);
        lambdaQueryWrapper.eq(User::getMobile, mobile);
        lambdaQueryWrapper.eq(User::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        lambdaQueryWrapper.last("limit 1");
        return this.baseMapper.selectOne(lambdaQueryWrapper);
    }

    /**
     * 设置用户
     *
     * @param user 用户
     */
    private void setUser(User user) {
        // 断言用户是否存在
        User userByAccount = this.selectByAccount(user.getAccount());
        if (ObjectUtils.isNotEmpty(userByAccount) && !userByAccount.isNew()) {
            throw new KibanException(USER_EXISTED);
        }
        // 生成加密密码
        user.setPassword(ShiroKitUtil.encrypt(this.getUserPass(user.getAccount(), user.getPassword()), user.getAccount()));
        // 设置拼音
        user.setPinYin(Pinyin4jUtil.getPinyin(user.getName()));
        this.save(user);
    }

    /**
     * 获取用户密码
     *
     * @param account  账号
     * @param password 设置的密码
     * @return 设置了就用设置的，没设置就用默认的123456
     */
    private String getUserPass(String account, String password) {
        if (StringUtils.isBlank(password)) {
            return account + USERS_DEFAULT_PASSWORD;
        }
        return password;
    }

    /**
     * 设置用户组和用户关系
     *
     * @param dto            参数
     * @param userRegisterVO 返回结果
     * @param user           用户
     */
    private void setGroupUser(UserRegisterDTO dto, UserRegisterVO userRegisterVO, User user) {
        List<GroupDTO> groupDTOList = dto.getGroupDTOS();
        if (CollectionUtils.isEmpty(groupDTOList)) {
            throw new KibanException(PARAM_IS_BLANK);
        }
        List<GroupVO> groupVOList = new ArrayList<>();
        for (GroupDTO groupDTO : groupDTOList) {
            if (groupDTO.isNew()) {
                throw new KibanException(DATA_NOT_FOUND);
            }
            Group group = this.groupService.getById(groupDTO.getId());
            if (ObjectUtils.isEmpty(group)) {
                throw new KibanException(DATA_NOT_FOUND);
            }
            GroupUser groupUser = new GroupUser();
            groupUser.setUserId(user.getId());
            groupUser.setGroupId(REGULAR_USERS_GROUP);
            this.groupUserService.save(groupUser);
            groupVOList.add(this.groupConverter.toVO(group));
        }
        userRegisterVO.setGroupVOList(groupVOList);
    }

    /**
     * 设置用户和角色关系
     *
     * @param dto            参数
     * @param userRegisterVO 返回结果
     * @param user           用户
     */
    private void setUserRole(UserRegisterDTO dto, UserRegisterVO userRegisterVO, User user) {
        List<RoleDTO> roleDTOList = dto.getRoleDTOS();
        if (CollectionUtils.isEmpty(roleDTOList)) {
            throw new KibanException(PARAM_IS_BLANK);
        }
        List<RoleVO> roleVOList = new ArrayList<>();
        for (RoleDTO roleDTO : roleDTOList) {
            if (roleDTO.isNew()) {
                throw new KibanException(DATA_NOT_FOUND);
            }
            Role role = this.roleService.getById(roleDTO.getId());
            if (ObjectUtils.isEmpty(role)) {
                throw new KibanException(DATA_NOT_FOUND);
            }
            UserRole userRole = new UserRole();
            userRole.setUserId(user.getId());
            userRole.setRoleId(roleDTO.getId());
            this.userRoleService.save(userRole);
            roleVOList.add(this.roleConverter.toVO(role));
        }
        userRegisterVO.setRoleVOList(roleVOList);
    }

}
