package com.king.system.setup;

import com.king.system.domain.service.IAuthorityService;
import com.king.system.domain.service.IRoleAuthorityService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

import static com.king.common.constants.BizConstant.*;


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
        this.authorityService.initAuthority(1L, null, "系统管理", MENU, "GET", "/system", null, 1, "系统管理");
        this.authorityService.initAuthority(2L, null, "数据字典", MENU, "GET", "/dictionary", null, 2, "数据字典");
        this.authorityService.initAuthority(3L, null, "文件对象", MENU, "GET", "/file", null, 3, "文件对象");
        this.authorityService.initAuthority(4L, null, "代码生成器", MENU, "GET", "/code-gen", null, 4, "代码生成器");
    }

    private void initPage() {
        //1000-9999 页面
        this.authorityService.initAuthority(1000L, 1L, "用户管理", PAGE, "GET", "/user", null, 1, "用户管理");
        this.authorityService.initAuthority(1001L, 1L, "角色管理", PAGE, "GET", "/role", null, 2, "角色管理");
        this.authorityService.initAuthority(1002L, 1L, "用户组管理", PAGE, "GET", "/group", null, 3, "用户组管理");
        this.authorityService.initAuthority(1003L, 1L, "资源权限管理", PAGE, "GET", "/authority", null, 4, "资源权限管理");
        this.authorityService.initAuthority(1004L, 1L, "用户角色管理", PAGE, "GET", "/user-group", null, 5, "用户角色管理");
        this.authorityService.initAuthority(1005L, 1L, "用户组用户管理", PAGE, "GET", "/group-user", null, 6, "用户组用户管理");
        this.authorityService.initAuthority(1006L, 1L, "角色资源管理", PAGE, "GET", "/role-authority", null, 7, "角色资源管理");
        this.authorityService.initAuthority(1007L, 1L, "系统日志", PAGE, "GET", "/sys-log", null, 8, "系统日志");
        this.authorityService.initAuthority(1008L, 1L, "登陆用户管理", PAGE, "GET", "/login-user", null, 8, "登陆用户管理");
        this.authorityService.initAuthority(2000L, 2L, "数据字典类型管理", PAGE, "GET", "/dictionary-type", null, 1, "数据字典类型管理");
        this.authorityService.initAuthority(2001L, 2L, "数据字典数据管理", PAGE, "GET", "/dictionary-item", null, 2, "数据字典数据管理");
        this.authorityService.initAuthority(3000L, 3L, "文件对象", PAGE, "GET", "/file-object", null, 1, "文件对象");
        this.authorityService.initAuthority(3001L, 3L, "文件对象关系", PAGE, "GET", "/file-index", null, 2, "文件对象关系");
        this.authorityService.initAuthority(4000L, 4L, "代码生成器", PAGE, "GET", "/code-gen", null, 8, "代码生成器");
    }

    private void initButton() {
        //1000000-9999999 按钮

    }


    private void initInterface() {
        this.initInterfaceSystem();
        this.initInterfaceDictionary();
        this.initInterfaceFile();
        this.initInterfaceGenerator();
    }

    private void initInterfaceSystem() {
        //10000000 之后是接口，每个页面预留500接口
        //用户 10000000-10000499
        this.authorityService.initAuthority(10000000L, 1000L, "用户-新增", INTERFACE, "POST", "/user", null, 1, "用户-新增");
        this.authorityService.initAuthority(10000001L, 1000L, "用户-管理员添加用户", INTERFACE, "POST", "/user/add-user", null, 1, "用户-管理员添加用户");
        this.authorityService.initAuthority(10000002L, 1000L, "用户-分页查询", INTERFACE, "POST", "/user/page", null, 1, "用户-分页查询");
        this.authorityService.initAuthority(10000003L, 1000L, "用户-查询", INTERFACE, "GET", "/user/*.", null, 1, "用户-查询");
        this.authorityService.initAuthority(10000004L, 1000L, "用户-修改", INTERFACE, "PUT", "/user", null, 1, "用户-修改");
        this.authorityService.initAuthority(10000005L, 1000L, "用户-删除", INTERFACE, "DELETE", "/user/*.", null, 1, "用户-删除");
        //角色 10000500-10000999
        this.authorityService.initAuthority(10000500L, 1001L, "角色-新增", INTERFACE, "POST", "/role", null, 1, "角色-新增");
        this.authorityService.initAuthority(10000501L, 1001L, "角色-分页查询", INTERFACE, "POST", "/role/page", null, 1, "角色-分页查询");
        this.authorityService.initAuthority(10000502L, 1001L, "角色-查询", INTERFACE, "GET", "/role/*.", null, 1, "角色-查询");
        this.authorityService.initAuthority(10000503L, 1001L, "角色-修改", INTERFACE, "PUT", "/role", null, 1, "角色-修改");
        this.authorityService.initAuthority(10000504L, 1001L, "角色-删除", INTERFACE, "DELETE", "/role/*.", null, 1, "角色-删除");
        //用户组 10001000-10001499
        this.authorityService.initAuthority(10001000L, 1002L, "用户组-新增", INTERFACE, "POST", "/group", null, 1, "用户组-新增");
        this.authorityService.initAuthority(10001001L, 1002L, "用户组-分页查询", INTERFACE, "POST", "/group/page", null, 1, "用户组-分页查询");
        this.authorityService.initAuthority(10001002L, 1002L, "用户组-查询", INTERFACE, "GET", "/group/*.", null, 1, "用户组-查询");
        this.authorityService.initAuthority(10001003L, 1002L, "用户组-修改", INTERFACE, "PUT", "/group", null, 1, "用户组-修改");
        this.authorityService.initAuthority(10001004L, 1002L, "用户组-删除", INTERFACE, "DELETE", "/group/*.", null, 1, "用户组-删除");
        //资源权限 10001500-10001999
        this.authorityService.initAuthority(10001500L, 1003L, "资源权限-新增", INTERFACE, "POST", "/authority", null, 1, "资源权限-新增");
        this.authorityService.initAuthority(10001501L, 1003L, "资源权限-分页查询", INTERFACE, "POST", "/authority/page", null, 1, "资源权限-分页查询");
        this.authorityService.initAuthority(10001502L, 1003L, "资源权限-查询", INTERFACE, "GET", "/authority/*.", null, 1, "资源权限-查询");
        this.authorityService.initAuthority(10001503L, 1003L, "资源权限-修改", INTERFACE, "PUT", "/authority", null, 1, "资源权限-修改");
        this.authorityService.initAuthority(10001504L, 1003L, "资源权限-删除", INTERFACE, "DELETE", "/authority/*.", null, 1, "资源权限-删除");
        //用户角色 10002000-10002499
        this.authorityService.initAuthority(10002000L, 1004L, "用户角色-新增", INTERFACE, "POST", "/user-role", null, 1, "用户角色-新增");
        this.authorityService.initAuthority(10002001L, 1004L, "用户角色-分页查询", INTERFACE, "POST", "/user-role/page", null, 1, "用户角色-分页查询");
        this.authorityService.initAuthority(10002002L, 1004L, "用户角色-查询", INTERFACE, "GET", "/user-role/*.", null, 1, "用户角色-查询");
        this.authorityService.initAuthority(10002003L, 1004L, "用户角色-修改", INTERFACE, "PUT", "/user-role", null, 1, "用户角色-修改");
        this.authorityService.initAuthority(10002004L, 1004L, "用户角色-删除", INTERFACE, "DELETE", "/user-role/*.", null, 1, "用户角色-删除");
        //用户组用户 10002500-10002999
        this.authorityService.initAuthority(10002500L, 1005L, "用户组用户-新增", INTERFACE, "POST", "/group-user", null, 1, "用户组用户-新增");
        this.authorityService.initAuthority(10002501L, 1005L, "用户组用户-分页查询", INTERFACE, "POST", "/group-user/page", null, 1, "用户组用户-分页查询");
        this.authorityService.initAuthority(10002502L, 1005L, "用户组用户-查询", INTERFACE, "GET", "/group-user/*.", null, 1, "用户组用户-查询");
        this.authorityService.initAuthority(10002503L, 1005L, "用户组用户-修改", INTERFACE, "PUT", "/group-user", null, 1, "用户组用户-修改");
        this.authorityService.initAuthority(10002504L, 1005L, "用户组用户-删除", INTERFACE, "DELETE", "/group-user/*.", null, 1, "用户组用户-删除");
        //角色资源 10003000-10003499
        this.authorityService.initAuthority(10003000L, 1006L, "角色资源-新增", INTERFACE, "POST", "/role-authority", null, 1, "角色资源-新增");
        this.authorityService.initAuthority(10003001L, 1006L, "角色资源-分页查询", INTERFACE, "POST", "/role-authority/page", null, 1, "角色资源-分页查询");
        this.authorityService.initAuthority(10003002L, 1006L, "角色资源-查询", INTERFACE, "GET", "/role-authority/*.", null, 1, "角色资源-查询");
        this.authorityService.initAuthority(10003003L, 1006L, "角色资源-修改", INTERFACE, "PUT", "/role-authority", null, 1, "角色资源-修改");
        this.authorityService.initAuthority(10003004L, 1006L, "角色资源-删除", INTERFACE, "DELETE", "/role-authority/*.", null, 1, "角色资源-删除");
        //系统日志 10003500-10003999
        this.authorityService.initAuthority(10003500L, 1007L, "系统日志-新增", INTERFACE, "POST", "/sys-log", null, 1, "系统日志-新增");
        this.authorityService.initAuthority(10003501L, 1007L, "系统日志-分页查询", INTERFACE, "POST", "/sys-log/page", null, 1, "系统日志-分页查询");
        this.authorityService.initAuthority(10003502L, 1007L, "系统日志-查询", INTERFACE, "GET", "/sys-log/*.", null, 1, "系统日志-查询");
        this.authorityService.initAuthority(10003503L, 1007L, "系统日志-修改", INTERFACE, "PUT", "/sys-log", null, 1, "系统日志-修改");
        this.authorityService.initAuthority(10003504L, 1007L, "系统日志-删除", INTERFACE, "DELETE", "/sys-log/*.", null, 1, "系统日志-删除");
        //登陆用户管理 10004000-10004499
        this.authorityService.initAuthority(10004000L, 1008L, "登陆用户管理-当前登录用户查询", INTERFACE, "POST", "/user/login-user", null, 1, "登陆用户管理-当前登录用户查询");
        this.authorityService.initAuthority(10004001L, 1008L, "登陆用户管理-踢用户下线", INTERFACE, "POST", "/user/offline", null, 1, "登陆用户管理-踢用户下线");
    }

    private void initInterfaceGenerator() {
        //代码生成器 40000000-40000499
        this.authorityService.initAuthority(40000000L, 4000L, "代码生成器-新增", INTERFACE, "POST", "/code-gen", null, 1, "代码生成器-新增");
        this.authorityService.initAuthority(40000001L, 4000L, "代码生成器-测试", INTERFACE, "GET", "/code-gen/test", null, 1, "代码生成器-测试");
    }

    private void initInterfaceDictionary() {
        //数据字典类型管理 20000000-20000499
        this.authorityService.initAuthority(20000000L, 2000L, "数据字典节点信息-新增", INTERFACE, "POST", "/dictionary-type", null, 1, "数据字典节点信息-新增");
        this.authorityService.initAuthority(20000001L, 2000L, "数据字典节点信息-修改", INTERFACE, "PUT", "/dictionary-type", null, 1, "数据字典节点信息-修改");
        this.authorityService.initAuthority(20000002L, 2000L, "数据字典节点信息-删除", INTERFACE, "DELETE", "/dictionary-type/*.", null, 1, "数据字典节点信息-删除");
        this.authorityService.initAuthority(20000003L, 2000L, "数据字典节点信息-批量删除", INTERFACE, "POST", "/dictionary-type/del/batch", null, 1, "数据字典节点信息-批量删除");
        this.authorityService.initAuthority(20000004L, 2000L, "数据字典节点信息-查询", INTERFACE, "GET", "/dictionary-type/*.", null, 1, "数据字典节点信息-查询");
        this.authorityService.initAuthority(20000005L, 2000L, "数据字典节点信息-查询所有", INTERFACE, "GET", "/dictionary-type", null, 1, "数据字典节点信息-查询所有");
        this.authorityService.initAuthority(20000006L, 2000L, "数据字典节点信息-分页查询", INTERFACE, "POST", "/dictionary-type/page", null, 1, "数据字典节点信息-分页查询");
        //数据字典数据管理 2000500-2000999
        this.authorityService.initAuthority(20000500L, 2001L, "数据字典数据管理-新增", INTERFACE, "POST", "/dictionary-item", null, 1, "数据字典数据管理-新增");
        this.authorityService.initAuthority(20000501L, 2001L, "数据字典数据管理-修改", INTERFACE, "PUT", "/dictionary-item", null, 1, "数据字典数据管理-修改");
        this.authorityService.initAuthority(20000502L, 2001L, "数据字典数据管理-删除", INTERFACE, "DELETE", "/dictionary-item/*.", null, 1, "数据字典数据管理-删除");
        this.authorityService.initAuthority(20000503L, 2001L, "数据字典数据管理-批量删除", INTERFACE, "POST", "/dictionary-item/del/batch", null, 1, "数据字典数据管理-批量删除");
        this.authorityService.initAuthority(20000504L, 2001L, "数据字典数据管理-查询", INTERFACE, "GET", "/dictionary-item/*.", null, 1, "数据字典数据管理-查询");
        this.authorityService.initAuthority(20000505L, 2001L, "数据字典数据管理-查询所有", INTERFACE, "GET", "/dictionary-item", null, 1, "数据字典数据管理-查询所有");
        this.authorityService.initAuthority(20000506L, 2001L, "数据字典数据管理-分页查询", INTERFACE, "POST", "/dictionary-item/page", null, 1, "数据字典数据管理-分页查询");

    }

    private void initInterfaceFile() {
        //文件对象 30000000-30000499
        this.authorityService.initAuthority(30000000L, 3000L, "文件对象-上传", INTERFACE, "POST", "/file-object", null, 1, "文件对象-上传");
        this.authorityService.initAuthority(30000001L, 3000L, "文件对象-下载校验", INTERFACE, "GET", "/file-object/download-check", null, 1, "文件对象-下载校验");
        this.authorityService.initAuthority(30000002L, 3000L, "文件对象-下载", INTERFACE, "POST", "/file-object/download", null, 1, "文件对象-下载");
        this.authorityService.initAuthority(30000003L, 3000L, "文件对象-多文件下载校验", INTERFACE, "GET", "/file-object/mul-download-check", null, 1, "文件对象-多文件下载校验");
        this.authorityService.initAuthority(30000004L, 3000L, "文件对象-多文件下载", INTERFACE, "POST", "/file-object/mul-download", null, 1, "文件对象-多文件下载");
        this.authorityService.initAuthority(30000005L, 3000L, "文件对象-批量删除", INTERFACE, "POST", "/file-object/del", null, 1, "文件对象-批量删除");
        this.authorityService.initAuthority(30000006L, 3000L, "文件对象-查询", INTERFACE, "GET", "/file-object/*.", null, 1, "文件对象-查询");
        this.authorityService.initAuthority(30000007L, 3000L, "文件对象-分页查询", INTERFACE, "POST", "/file-object/page", null, 1, "文件对象-分页查询");
        this.authorityService.initAuthority(30000008L, 3000L, "文件对象-导出测试", INTERFACE, "GET", "/file-object/export", null, 1, "文件对象-导出测试");
        //文件对象关系 30000500-30000999
        this.authorityService.initAuthority(30000500L, 3001L, "文件对象关系-新增", INTERFACE, "POST", "/file-index", null, 1, "文件对象关系-新增");
        this.authorityService.initAuthority(30000501L, 3001L, "文件对象关系-修改", INTERFACE, "PUT", "/file-index", null, 1, "文件对象关系-修改");
        this.authorityService.initAuthority(30000502L, 3001L, "文件对象关系-批量删除", INTERFACE, "POST", "/file-index/del/batch", null, 1, "文件对象关系-批量删除");
        this.authorityService.initAuthority(30000503L, 3001L, "文件对象关系-查询", INTERFACE, "GET", "/file-index/*.", null, 1, "文件对象关系-查询");
        this.authorityService.initAuthority(30000504L, 3001L, "文件对象关系-分页查询", INTERFACE, "POST", "/file-index/page", null, 1, "文件对象关系-分页查询");
    }

    /**
     * 初始化角色资源
     */
    public void initRoleAuthority() {
        this.initRoleAuthorityOrdinary();
        this.initRoleAuthorityRoot();
    }

    private void initRoleAuthorityOrdinary() {
        this.roleAuthorityService.initRoleAuthority(2L, 2L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000000L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000001L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000002L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000003L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000004L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000005L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000006L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000500L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000501L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000502L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000503L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000504L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000505L);
        this.roleAuthorityService.initRoleAuthority(2L, 20000506L);
        this.roleAuthorityService.initRoleAuthority(2L, 3L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000000L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000001L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000002L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000003L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000004L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000005L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000006L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000007L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000008L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000500L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000501L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000502L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000503L);
        this.roleAuthorityService.initRoleAuthority(2L, 30000504L);
        this.roleAuthorityService.initRoleAuthority(2L, 4L);
        this.roleAuthorityService.initRoleAuthority(2L, 40000000L);
        this.roleAuthorityService.initRoleAuthority(2L, 40000001L);
    }

    private void initRoleAuthorityRoot() {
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
        this.roleAuthorityService.initRoleAuthority(3L, 10000000L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000001L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000002L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000003L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000004L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000005L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000500L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000501L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000502L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000503L);
        this.roleAuthorityService.initRoleAuthority(3L, 10000504L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001000L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001001L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001002L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001003L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001004L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001500L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001501L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001502L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001503L);
        this.roleAuthorityService.initRoleAuthority(3L, 10001504L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002000L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002001L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002002L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002003L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002004L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002500L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002501L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002502L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002503L);
        this.roleAuthorityService.initRoleAuthority(3L, 10002504L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003000L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003001L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003002L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003003L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003004L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003500L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003501L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003502L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003503L);
        this.roleAuthorityService.initRoleAuthority(3L, 10003504L);
        this.roleAuthorityService.initRoleAuthority(3L, 10004000L);
        this.roleAuthorityService.initRoleAuthority(3L, 10004001L);
        this.roleAuthorityService.initRoleAuthority(3L, 2L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000000L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000001L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000002L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000003L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000004L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000005L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000006L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000500L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000501L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000502L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000503L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000504L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000505L);
        this.roleAuthorityService.initRoleAuthority(3L, 20000506L);
        this.roleAuthorityService.initRoleAuthority(3L, 3L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000000L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000001L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000002L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000003L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000004L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000005L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000006L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000007L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000008L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000500L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000501L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000502L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000503L);
        this.roleAuthorityService.initRoleAuthority(3L, 30000504L);
        this.roleAuthorityService.initRoleAuthority(3L, 4L);
        this.roleAuthorityService.initRoleAuthority(3L, 40000000L);
        this.roleAuthorityService.initRoleAuthority(3L, 40000001L);
    }

}
