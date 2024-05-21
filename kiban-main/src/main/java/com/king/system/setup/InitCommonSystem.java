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
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static com.king.common.constants.BizConstant.INTERFACE;
import static com.king.common.constants.RedisConstant.FILE_STORAGE_TYPE;


/**
 * @author: ZengL
 * @description 初始化角色和权限的关系
 * @since 2024/3/7
 */
@Slf4j
@Component
@Order(2)
@Transactional(rollbackFor = Exception.class)
public class InitCommonSystem implements CommandLineRunner {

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
        CompletableFuture.runAsync(this::initCommonSystem);
    }

    private void initCommonSystem() {
        log.error("开始加载initCommonSystem");
        RedisUtil.set(FILE_STORAGE_TYPE, "1");
        this.initUserRoleGroup.initUser();
        this.initUserRoleGroup.initRole();
        this.initUserRoleGroup.initUserRole();
        this.initUserRoleGroup.initGroup();
        this.initUserRoleGroup.initGroupUser();
        this.initAuthority.initAuthority();
        this.initAuthority.initRoleAuthority();
        //最后等全部加载完成之后在进行关系的初始化
        this.loadRoleAuthority(null);
        log.error("结束加载initCommonSystem");
    }


    /**
     * 根据角色和资源的关系进行绑定，此处做的是动态加载，不会全部删除key，以免造成异常
     * 1.根据角色查找到资源
     * 2.根据资源的请求方式进行分组
     * 3.按照AUTHORITIES_INFO的规则，查出redis原来的结果
     * 4.取出当前查询的结果
     * 5.得到增加的和删除的做相应的操作
     */
    public void loadRoleAuthority(List<Role> roleList) {
        if (CollectionUtils.isEmpty(roleList)) {
            roleList = this.roleService.list();
        }
        if (CollectionUtils.isNotEmpty(roleList)) {
            for (Role role : roleList) {
                //1.根据角色查找到资源
                List<Authority> authorities = this.roleAuthorityService.selectAuthorityByRoles(Collections.singletonList(role.getId()));
                authorities.removeIf(item -> !INTERFACE.equals(item.getType()));
                if (CollectionUtils.isNotEmpty(authorities)) {
                    //2.根据资源的请求方式进行分组
                    Map<String, List<Authority>> authorityMap = authorities.stream().collect(Collectors.groupingBy(Authority::getHttpMethod));
                    authorityMap.forEach((method, authorityList) -> {
                        //3.按照AUTHORITIES_INFO的规则，查出redis原来的结果
                        String key = String.format(RedisConstant.AUTHORITIES_INFO, role.getId(), method);
                        Set<String> redisAuthorities = RedisUtil.sGet(key);
                        //4.取出当前查询的结果
                        Set<String> dbAuthorities = authorityList.stream().map(Authority::getUrl).collect(Collectors.toSet());
                        //5.得到增加的和删除的做相应的操作
                        for (Object auth : CollectionUtils.removeAll(dbAuthorities, redisAuthorities)) {
                            RedisUtil.sSet(key, String.valueOf(auth));
                        }
                        for (Object auth : CollectionUtils.removeAll(redisAuthorities, dbAuthorities)) {
                            RedisUtil.sDel(key, String.valueOf(auth));
                        }
                    });
                }
            }
        }
    }
}
