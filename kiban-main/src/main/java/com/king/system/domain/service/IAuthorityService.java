package com.king.system.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.system.domain.entity.Authority;
import com.king.system.dto.page.AuthorityPageCondition;

import java.util.List;

/**
 * 权限
 *
 * @author ZengL
 */
public interface IAuthorityService extends IService<Authority> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<Authority> page(AuthorityPageCondition condition);

    /**
     * 权限
     *
     * @param ids ids
     * @return 资源权限
     */
    List<Authority> selectMenusByIds(List<Long> ids);

    /**
     * 初始化资源权限
     * 按钮和接口前三位标记为页面特征
     * 1. 菜单 id 1-999
     * 2. 页面 id 1000-9999
     * 3. 按钮 id 1000000-9999999
     * 4. 接口 id 10000000+ 之后是，每个页面预留500接口
     *
     * @param id          id
     * @param parentId    父组id
     * @param name        名称
     * @param type        type
     * @param httpMethod  httpMethod
     * @param url         url
     * @param icon        图标
     * @param sequence    资源排序
     * @param description 描述
     */
    void initAuthority(Long id, Long parentId, String name, String type, String httpMethod, String url, String icon, Integer sequence, String description);
}
