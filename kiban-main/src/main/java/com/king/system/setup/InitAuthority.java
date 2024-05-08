package com.king.system.setup;

import com.king.system.domain.service.IAuthorityService;
import com.king.system.domain.service.IRoleAuthorityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static com.king.common.constants.BizConstant.INTERFACE;


/**
 * @author ZengL
 * @description 系统管理数据初始化
 * @since 2023/11/21
 */
@Slf4j
@Component
public class InitAuthority {

    @Resource
    private IAuthorityService authorityService;
    @Resource
    private IRoleAuthorityService roleAuthorityService;

    /**
     * 初始化资源权限
     */
    public void initAuthority() {
        //1-999 菜单
        this.initMenu();
        //1000-9999 页面
        this.initPage();
        //10000-99999 按钮
        this.initButton();
        //100000 之后是接口，每个页面预留500接口
        this.initInterface();
    }

    private void initMenu() {
        //1-999 菜单
        this.authorityService.initAuthority(1L, null, "系统管理", "MENU", "GET", null, null, 1, "系统管理");
    }

    private void initPage() {
        //1000-9999 页面
        this.authorityService.initAuthority(1000L, 1L, "用户管理", "PAGE", "GET", null, null, 1, "用户管理");
        this.authorityService.initAuthority(1001L, 1L, "角色管理", "PAGE", "GET", null, null, 2, "角色管理");
        this.authorityService.initAuthority(1002L, 1L, "用户组管理", "PAGE", "GET", null, null, 3, "用户组管理");
        this.authorityService.initAuthority(1003L, 1L, "资源权限管理", "PAGE", "GET", null, null, 4, "资源权限管理");
        this.authorityService.initAuthority(1004L, 1L, "用户角色管理", "PAGE", "GET", null, null, 5, "用户角色管理");
        this.authorityService.initAuthority(1005L, 1L, "用户组用户管理", "PAGE", "GET", null, null, 6, "用户组用户管理");
        this.authorityService.initAuthority(1006L, 1L, "角色资源管理", "PAGE", "GET", null, null, 7, "角色资源管理");
        this.authorityService.initAuthority(1007L, 1L, "系统日志", "PAGE", "GET", null, null, 8, "系统日志");
        this.authorityService.initAuthority(1008L, 1L, "代码生成器", "PAGE", "GET", null, null, 8, "代码生成器");
        this.authorityService.initAuthority(1009L, 1L, "登陆用户管理", "PAGE", "GET", null, null, 8, "登陆用户管理");
        this.authorityService.initAuthority(1010L, 1L, "数据字典类型管理", "PAGE", "GET", null, null, 8, "数据字典类型管理");
        this.authorityService.initAuthority(1011L, 1L, "数据字典数据管理", "PAGE", "GET", null, null, 8, "数据字典数据管理");
    }

    private void initButton() {
        //10000-99999 按钮
    }

    private void initInterface() {
        //100000 之后是接口，每个页面预留500接口
        //代码生成器 100000-100499
        this.authorityService.initAuthority(100000L, 1008L, "代码生成器-新增", INTERFACE, "POST", "/code-gen", null, 1, "代码生成器-新增");
        this.authorityService.initAuthority(100001L, 1008L, "代码生成器-测试", INTERFACE, "GET", "/code-gen/test", null, 1, "代码生成器-测试");
        //用户 100500-100999
        this.authorityService.initAuthority(100500L, 1000L, "用户-新增", INTERFACE, "POST", "/user", null, 1, "用户-新增");
        this.authorityService.initAuthority(100501L, 1000L, "用户-管理员添加用户", INTERFACE, "POST", "/user/add-user", null, 1, "用户-管理员添加用户");
        this.authorityService.initAuthority(100502L, 1000L, "用户-分页查询", INTERFACE, "POST", "/user/page", null, 1, "用户-分页查询");
        this.authorityService.initAuthority(100503L, 1000L, "用户-查询", INTERFACE, "GET", "/user/*.", null, 1, "用户-查询");
        this.authorityService.initAuthority(100504L, 1000L, "用户-修改", INTERFACE, "PUT", "/user", null, 1, "用户-修改");
        this.authorityService.initAuthority(100505L, 1000L, "用户-删除", INTERFACE, "DELETE", "/user/*.", null, 1, "用户-删除");
        //角色 101000-101499
        this.authorityService.initAuthority(101000L, 1001L, "角色-新增", INTERFACE, "POST", "/role", null, 1, "角色-新增");
        this.authorityService.initAuthority(101001L, 1001L, "角色-分页查询", INTERFACE, "POST", "/role/page", null, 1, "角色-分页查询");
        this.authorityService.initAuthority(101002L, 1001L, "角色-查询", INTERFACE, "GET", "/role/*.", null, 1, "角色-查询");
        this.authorityService.initAuthority(101003L, 1001L, "角色-修改", INTERFACE, "PUT", "/role", null, 1, "角色-修改");
        this.authorityService.initAuthority(101004L, 1001L, "角色-删除", INTERFACE, "DELETE", "/role/*.", null, 1, "角色-删除");
        //用户组 101500-101999
        this.authorityService.initAuthority(101500L, 1002L, "用户组-新增", INTERFACE, "POST", "/group", null, 1, "用户组-新增");
        this.authorityService.initAuthority(101501L, 1002L, "用户组-分页查询", INTERFACE, "POST", "/group/page", null, 1, "用户组-分页查询");
        this.authorityService.initAuthority(101502L, 1002L, "用户组-查询", INTERFACE, "GET", "/group/*.", null, 1, "用户组-查询");
        this.authorityService.initAuthority(101503L, 1002L, "用户组-修改", INTERFACE, "PUT", "/group", null, 1, "用户组-修改");
        this.authorityService.initAuthority(101504L, 1002L, "用户组-删除", INTERFACE, "DELETE", "/group/*.", null, 1, "用户组-删除");
        //资源权限 102000-102499
        this.authorityService.initAuthority(102000L, 1003L, "资源权限-新增", INTERFACE, "POST", "/authority", null, 1, "资源权限-新增");
        this.authorityService.initAuthority(102001L, 1003L, "资源权限-分页查询", INTERFACE, "POST", "/authority/page", null, 1, "资源权限-分页查询");
        this.authorityService.initAuthority(102002L, 1003L, "资源权限-查询", INTERFACE, "GET", "/authority/*.", null, 1, "资源权限-查询");
        this.authorityService.initAuthority(102003L, 1003L, "资源权限-修改", INTERFACE, "PUT", "/authority", null, 1, "资源权限-修改");
        this.authorityService.initAuthority(102004L, 1003L, "资源权限-删除", INTERFACE, "DELETE", "/authority/*.", null, 1, "资源权限-删除");
        //用户角色 102500-102999
        this.authorityService.initAuthority(102500L, 1004L, "用户角色-新增", INTERFACE, "POST", "/user-role", null, 1, "用户角色-新增");
        this.authorityService.initAuthority(102501L, 1004L, "用户角色-分页查询", INTERFACE, "POST", "/user-role/page", null, 1, "用户角色-分页查询");
        this.authorityService.initAuthority(102502L, 1004L, "用户角色-查询", INTERFACE, "GET", "/user-role/*.", null, 1, "用户角色-查询");
        this.authorityService.initAuthority(102503L, 1004L, "用户角色-修改", INTERFACE, "PUT", "/user-role", null, 1, "用户角色-修改");
        this.authorityService.initAuthority(102504L, 1004L, "用户角色-删除", INTERFACE, "DELETE", "/user-role/*.", null, 1, "用户角色-删除");
        //用户组用户 103000-103499
        this.authorityService.initAuthority(103000L, 1005L, "用户组用户-新增", INTERFACE, "POST", "/group-user", null, 1, "用户组用户-新增");
        this.authorityService.initAuthority(103001L, 1005L, "用户组用户-分页查询", INTERFACE, "POST", "/group-user/page", null, 1, "用户组用户-分页查询");
        this.authorityService.initAuthority(103002L, 1005L, "用户组用户-查询", INTERFACE, "GET", "/group-user/*.", null, 1, "用户组用户-查询");
        this.authorityService.initAuthority(103003L, 1005L, "用户组用户-修改", INTERFACE, "PUT", "/group-user", null, 1, "用户组用户-修改");
        this.authorityService.initAuthority(103004L, 1005L, "用户组用户-删除", INTERFACE, "DELETE", "/group-user/*.", null, 1, "用户组用户-删除");
        //角色资源 103500-103999
        this.authorityService.initAuthority(103500L, 1006L, "角色资源-新增", INTERFACE, "POST", "/role-authority", null, 1, "角色资源-新增");
        this.authorityService.initAuthority(103501L, 1006L, "角色资源-分页查询", INTERFACE, "POST", "/role-authority/page", null, 1, "角色资源-分页查询");
        this.authorityService.initAuthority(103502L, 1006L, "角色资源-查询", INTERFACE, "GET", "/role-authority/*.", null, 1, "角色资源-查询");
        this.authorityService.initAuthority(103503L, 1006L, "角色资源-修改", INTERFACE, "PUT", "/role-authority", null, 1, "角色资源-修改");
        this.authorityService.initAuthority(103504L, 1006L, "角色资源-删除", INTERFACE, "DELETE", "/role-authority/*.", null, 1, "角色资源-删除");
        //系统日志 104000-104499
        this.authorityService.initAuthority(104000L, 1007L, "系统日志-新增", INTERFACE, "POST", "/sys-log", null, 1, "系统日志-新增");
        this.authorityService.initAuthority(104001L, 1007L, "系统日志-分页查询", INTERFACE, "POST", "/sys-log/page", null, 1, "系统日志-分页查询");
        this.authorityService.initAuthority(104002L, 1007L, "系统日志-查询", INTERFACE, "GET", "/sys-log/*.", null, 1, "系统日志-查询");
        this.authorityService.initAuthority(104003L, 1007L, "系统日志-修改", INTERFACE, "PUT", "/sys-log", null, 1, "系统日志-修改");
        this.authorityService.initAuthority(104004L, 1007L, "系统日志-删除", INTERFACE, "DELETE", "/sys-log/*.", null, 1, "系统日志-删除");
        //登陆用户管理 104500-104999
        this.authorityService.initAuthority(104500L, 1009L, "登陆用户管理-当前登录用户查询", INTERFACE, "POST", "/user/login-user", null, 1, "登陆用户管理-当前登录用户查询");
        this.authorityService.initAuthority(104501L, 1009L, "登陆用户管理-踢用户下线", INTERFACE, "POST", "/user/offline", null, 1, "登陆用户管理-踢用户下线");
        //数据字典类型管理 105000-105499
        this.authorityService.initAuthority(105000L, 1010L, "数据字典节点信息-新增", INTERFACE, "POST", "/dictionary-type", null, 1, "数据字典节点信息-新增");
        this.authorityService.initAuthority(105001L, 1010L, "数据字典节点信息-修改", INTERFACE, "PUT", "/dictionary-type", null, 1, "数据字典节点信息-修改");
        this.authorityService.initAuthority(105002L, 1010L, "数据字典节点信息-删除", INTERFACE, "DELETE", "/dictionary-type/*.", null, 1, "数据字典节点信息-删除");
        this.authorityService.initAuthority(105003L, 1010L, "数据字典节点信息-批量删除", INTERFACE, "POST", "/dictionary-type/del/batch", null, 1, "数据字典节点信息-批量删除");
        this.authorityService.initAuthority(105004L, 1010L, "数据字典节点信息-查询", INTERFACE, "GET", "/dictionary-type/*.", null, 1, "数据字典节点信息-查询");
        this.authorityService.initAuthority(105005L, 1010L, "数据字典节点信息-查询所有", INTERFACE, "GET", "/dictionary-type", null, 1, "数据字典节点信息-查询所有");
        this.authorityService.initAuthority(105006L, 1010L, "数据字典节点信息-分页查询", INTERFACE, "POST", "/dictionary-type/page", null, 1, "数据字典节点信息-分页查询");
        //数据字典数据管理 105500-105999
        this.authorityService.initAuthority(105500L, 1011L, "数据字典数据管理-新增", INTERFACE, "POST", "/dictionary-item", null, 1, "数据字典数据管理-新增");
        this.authorityService.initAuthority(105501L, 1011L, "数据字典数据管理-修改", INTERFACE, "PUT", "/dictionary-item", null, 1, "数据字典数据管理-修改");
        this.authorityService.initAuthority(105502L, 1011L, "数据字典数据管理-删除", INTERFACE, "DELETE", "/dictionary-item/*.", null, 1, "数据字典数据管理-删除");
        this.authorityService.initAuthority(105503L, 1011L, "数据字典数据管理-批量删除", INTERFACE, "POST", "/dictionary-item/del/batch", null, 1, "数据字典数据管理-批量删除");
        this.authorityService.initAuthority(105504L, 1011L, "数据字典数据管理-查询", INTERFACE, "GET", "/dictionary-item/*.", null, 1, "数据字典数据管理-查询");
        this.authorityService.initAuthority(105505L, 1011L, "数据字典数据管理-查询所有", INTERFACE, "GET", "/dictionary-item", null, 1, "数据字典数据管理-查询所有");
        this.authorityService.initAuthority(105506L, 1011L, "数据字典数据管理-分页查询", INTERFACE, "POST", "/dictionary-item/page", null, 1, "数据字典数据管理-分页查询");

    }


    /**
     * 初始化角色资源
     */
    public void initRoleAuthority() {
        this.roleAuthorityService.initRoleAuthority(2L, 1L);
        this.roleAuthorityService.initRoleAuthority(2L, 1008L);
        this.roleAuthorityService.initRoleAuthority(2L, 100000L);
        this.roleAuthorityService.initRoleAuthority(2L, 100001L);
        this.roleAuthorityService.initRoleAuthority(3L, 1L);
        this.roleAuthorityService.initRoleAuthority(3L, 1000L);
        this.roleAuthorityService.initRoleAuthority(3L, 1001L);
        this.roleAuthorityService.initRoleAuthority(3L, 1002L);
        this.roleAuthorityService.initRoleAuthority(3L, 1003L);
        this.roleAuthorityService.initRoleAuthority(3L, 1004L);
        this.roleAuthorityService.initRoleAuthority(3L, 1005L);
        this.roleAuthorityService.initRoleAuthority(3L, 1006L);
        this.roleAuthorityService.initRoleAuthority(3L, 1007L);
        this.roleAuthorityService.initRoleAuthority(3L, 1008L);
        this.roleAuthorityService.initRoleAuthority(3L, 100000L);
        this.roleAuthorityService.initRoleAuthority(3L, 100001L);
        this.roleAuthorityService.initRoleAuthority(3L, 100500L);
        this.roleAuthorityService.initRoleAuthority(3L, 100501L);
        this.roleAuthorityService.initRoleAuthority(3L, 100502L);
        this.roleAuthorityService.initRoleAuthority(3L, 100503L);
        this.roleAuthorityService.initRoleAuthority(3L, 100504L);
        this.roleAuthorityService.initRoleAuthority(3L, 100505L);
        this.roleAuthorityService.initRoleAuthority(3L, 101000L);
        this.roleAuthorityService.initRoleAuthority(3L, 101001L);
        this.roleAuthorityService.initRoleAuthority(3L, 101002L);
        this.roleAuthorityService.initRoleAuthority(3L, 101003L);
        this.roleAuthorityService.initRoleAuthority(3L, 101004L);
        this.roleAuthorityService.initRoleAuthority(3L, 101500L);
        this.roleAuthorityService.initRoleAuthority(3L, 101501L);
        this.roleAuthorityService.initRoleAuthority(3L, 101502L);
        this.roleAuthorityService.initRoleAuthority(3L, 101503L);
        this.roleAuthorityService.initRoleAuthority(3L, 101504L);
        this.roleAuthorityService.initRoleAuthority(3L, 102000L);
        this.roleAuthorityService.initRoleAuthority(3L, 102001L);
        this.roleAuthorityService.initRoleAuthority(3L, 102002L);
        this.roleAuthorityService.initRoleAuthority(3L, 102003L);
        this.roleAuthorityService.initRoleAuthority(3L, 102004L);
        this.roleAuthorityService.initRoleAuthority(3L, 102500L);
        this.roleAuthorityService.initRoleAuthority(3L, 102501L);
        this.roleAuthorityService.initRoleAuthority(3L, 102502L);
        this.roleAuthorityService.initRoleAuthority(3L, 102503L);
        this.roleAuthorityService.initRoleAuthority(3L, 102504L);
        this.roleAuthorityService.initRoleAuthority(3L, 103000L);
        this.roleAuthorityService.initRoleAuthority(3L, 103001L);
        this.roleAuthorityService.initRoleAuthority(3L, 103002L);
        this.roleAuthorityService.initRoleAuthority(3L, 103003L);
        this.roleAuthorityService.initRoleAuthority(3L, 103004L);
        this.roleAuthorityService.initRoleAuthority(3L, 103500L);
        this.roleAuthorityService.initRoleAuthority(3L, 103501L);
        this.roleAuthorityService.initRoleAuthority(3L, 103502L);
        this.roleAuthorityService.initRoleAuthority(3L, 103503L);
        this.roleAuthorityService.initRoleAuthority(3L, 103504L);
        this.roleAuthorityService.initRoleAuthority(3L, 104000L);
        this.roleAuthorityService.initRoleAuthority(3L, 104001L);
        this.roleAuthorityService.initRoleAuthority(3L, 104002L);
        this.roleAuthorityService.initRoleAuthority(3L, 104003L);
        this.roleAuthorityService.initRoleAuthority(3L, 104004L);
        this.roleAuthorityService.initRoleAuthority(3L, 104500L);
        this.roleAuthorityService.initRoleAuthority(3L, 104501L);
        this.roleAuthorityService.initRoleAuthority(3L, 105000L);
        this.roleAuthorityService.initRoleAuthority(3L, 105001L);
        this.roleAuthorityService.initRoleAuthority(3L, 105002L);
        this.roleAuthorityService.initRoleAuthority(3L, 105003L);
        this.roleAuthorityService.initRoleAuthority(3L, 105004L);
        this.roleAuthorityService.initRoleAuthority(3L, 105005L);
        this.roleAuthorityService.initRoleAuthority(3L, 105006L);
        this.roleAuthorityService.initRoleAuthority(3L, 105500L);
        this.roleAuthorityService.initRoleAuthority(3L, 105501L);
        this.roleAuthorityService.initRoleAuthority(3L, 105502L);
        this.roleAuthorityService.initRoleAuthority(3L, 105503L);
        this.roleAuthorityService.initRoleAuthority(3L, 105504L);
        this.roleAuthorityService.initRoleAuthority(3L, 105505L);
        this.roleAuthorityService.initRoleAuthority(3L, 105506L);
    }

}
