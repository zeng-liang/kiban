package com.king.system.setup;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.utils.RedisUtil;
import com.king.system.domain.entity.Authority;
import com.king.system.domain.entity.RoleAuthority;
import com.king.system.domain.service.IAuthorityService;
import com.king.system.domain.service.IRoleAuthorityService;
import com.king.system.domain.service.IRoleService;
import com.king.system.dto.page.AuthorityPageCondition;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static com.king.common.constants.BizConstant.AUTHORITIES_INFO;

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
        Set<String> keys = RedisUtil.keys(AUTHORITIES_INFO.substring(0, AUTHORITIES_INFO.indexOf("%s")));
        if (CollectionUtils.isNotEmpty(keys)) {
            RedisUtil.del(keys.toArray(new String[0]));
        }
        long total = this.authorityService.count();
        for (int i = 0; i < (total / 100) + 1; i++) {
            //1. 查询所有资源
            AuthorityPageCondition authorityPageCondition = new AuthorityPageCondition();
            authorityPageCondition.setPageSize(100);
            authorityPageCondition.setPageNum(i + 1);
            Page<Authority> page = this.authorityService.page(authorityPageCondition);
            List<Authority> authorities = page.getRecords();
            if (CollectionUtils.isNotEmpty(authorities)) {
                //2.删除url为空的资源
                authorities.removeIf(item -> StringUtils.isBlank(item.getUrl()));
                //3.根据资源方法和url分组
                Map<String, List<Authority>> authorityKeys = authorities.stream().collect(Collectors.groupingBy(item -> item.getHttpMethod() + item.getUrl()));
                authorityKeys.forEach((redisKey, values) -> {
                    //4.根据分组查找每个分组对应的角色
                    List<Long> authorityKeyList = values.stream().map(Authority::getId).collect(Collectors.toList());
                    List<RoleAuthority> roleAuthorities = this.roleAuthorityService.selectByAuthorityIds(authorityKeyList);
                    List<Long> roleIds = roleAuthorities.stream().map(RoleAuthority::getRoleId).collect(Collectors.toList());
                    List<String> roleIdStr = roleIds.stream().map(String::valueOf).collect(Collectors.toList());
                    //5. 将分组结果和角色关系存到redis
                    String key = String.format(AUTHORITIES_INFO, redisKey);
                    if (RedisUtil.exist(key)) {
                        String ids = RedisUtil.get(key);
                        roleIdStr.addAll(Arrays.asList(ids.split(",")));
                    }
                    roleIdStr = roleIdStr.stream().distinct().collect(Collectors.toList());
                    RedisUtil.set(key, String.join(",", roleIdStr));
                });
            }
        }
    }
}
