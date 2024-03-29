package com.king.system.setup;

import com.king.common.constants.enums.SexEnum;
import com.king.system.domain.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.LocalDate;


/**
 * @author ZengL
 * @since: 2023/11/21
 * @description: 系统管理数据初始化
 */
@Slf4j
@Component
public class InitUserRoleGroup {

    @Resource
    private IUserService userService;
    @Resource
    private IRoleService roleService;
    @Resource
    private IGroupService groupService;
    @Resource
    private IUserRoleService userRoleService;
    @Resource
    private IGroupUserService groupUserService;

    /**
     * 初始化用户角色
     */
    public void initUserRole() {
        this.userRoleService.initUserRole(1L, 1L);
        this.userRoleService.initUserRole(2L, 2L);
        this.userRoleService.initUserRole(3L, 3L);
    }

    /**
     * 初始化角色
     */
    public void initRole() {
        this.roleService.initRole(1L, "开发权限", "1", "开发权限，拥有所有权限，无需配置");
        this.roleService.initRole(2L, "普通用户", "1", "普通权限，需要配置");
        this.roleService.initRole(3L, "超级管理员", "1", "超级管理员权限，需要配置");
    }

    /**
     * 初始化用户组
     */
    public void initGroup() {
        this.groupService.initGroup(1L, null, "默认组", "100");
    }

    /**
     * 初始化用户组用户
     */
    public void initGroupUser() {
        this.groupUserService.initGroupUser(1L, 1L);
        this.groupUserService.initGroupUser(1L, 2L);
    }

    /**
     * 用户初始化
     */
    public void initUser() {
        this.userService.initUser(1L, "开发人员", 28, "admin", SexEnum.M.getValue(), LocalDate.of(1996, 3, 21), "admin", "admin123456", "超级超管", "admin@163.com", "18888888888", "0400-88888888", "0", "陕西省西安市", "622222199603216835");
        this.userService.initUser(2L, "普通用户", 29, "ordinary", SexEnum.F.getValue(), LocalDate.of(1996, 3, 21), "ordinary", "ordinary123456", "普通用户", "ordinary@163.com", "18788888888", "0400-77777777", "2", "甘肃省张掖市", "622222199603216873");
        this.userService.initUser(3L, "超级管理员", 30, "root", SexEnum.F.getValue(), LocalDate.of(1996, 3, 21), "root", "root123456", "超管", "root@163.com", "18988888888", "0400-99999999", "1", "甘肃省张掖市", "622222199603216844");
    }

}
