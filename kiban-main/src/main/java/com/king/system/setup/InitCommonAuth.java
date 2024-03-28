package com.king.system.setup;

import com.king.common.constants.RedisConstant;
import com.king.common.utils.RedisUtil;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.entity.Role;
import com.king.system.domain.service.IAuthorityService;
import com.king.system.domain.service.IRoleAuthorityService;
import com.king.system.domain.service.IRoleService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;


/**
 * @author: ZengL
 * @since: 2024/3/7
 * @description: 初始化角色和权限的关系
 */
@Slf4j
@Component
@Order(2)
@Transactional(rollbackFor = Exception.class)
public class InitCommonAuth implements CommandLineRunner {

    @Resource
    private IRoleAuthorityService roleAuthorityService;
    @Resource
    private IAuthorityService authorityService;
    @Resource
    private IRoleService roleService;
    @Resource
    private InitAuthority initAuthority;
    @Resource
    private InitUserRoleGroup initUserRoleGroup;

    @Override
    public void run(String... args) {
        CompletableFuture.runAsync(this::initCommonAuth);
    }

    private void initCommonAuth() {
        this.initUserRoleGroup.initUser();
        this.initUserRoleGroup.initRole();
        this.initUserRoleGroup.initUserRole();
        this.initUserRoleGroup.initGroup();
        this.initUserRoleGroup.initGroupUser();
        this.initAuthority.initAuthority();
        this.initAuthority.initRoleAuthority();
        //最后等全部加载完成之后在进行关系的初始化
        this.loadRoleAuthority();
    }


    /**
     * 加载角色资源的关系
     * 将资源和页面绑定关系，存在一样的 httpMethod 和 url 是不一样的资源
     * 1.查询所有资源
     * 2.删除url为空的资源
     * 3.根据资源方法和url分组
     * 4.根据分组查找每个分组对应的角色
     * 5.将分组结果和角色关系存到redis
     */
    public void loadRoleAuthority() {
        Set<String> keys = RedisUtil.keys(RedisConstant.AUTHORITIES_INFO.substring(0, RedisConstant.AUTHORITIES_INFO.indexOf("%s")));
        if (CollectionUtils.isNotEmpty(keys)) {
            RedisUtil.del(keys.toArray(new String[0]));
        }
        List<Role> list = this.roleService.list();
        if (CollectionUtils.isNotEmpty(list)) {
            for (Role role : list) {
                List<Authority> authorities = this.roleAuthorityService.selectAuthorityByRoles(Collections.singletonList(role.getId()));
                authorities.removeIf(item -> StringUtils.isBlank(item.getUrl()));
                if (CollectionUtils.isNotEmpty(authorities)) {
                    for (Authority authority : authorities) {
                        String key = String.format(RedisConstant.AUTHORITIES_INFO, role.getId(), authority.getHttpMethod());
                        RedisUtil.sSet(key, authority.getUrl());
                    }
                }

            }
        }
    }
}
