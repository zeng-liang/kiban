package com.king.system.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ZengL
 * @since: 2022-01-14 17:24
 * @description: 资源菜单VO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("资源菜单")
public class AuthorityMenuVO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("表主键")
    private Long id;

    @ApiModelProperty("父级菜单id")
    private Long parent;

    @ApiModelProperty("资源名称")
    private String name;

    @ApiModelProperty("路由")
    private String url;

    @ApiModelProperty("菜单图标")
    private String icon;

    @ApiModelProperty(value = "资源类型MENU、PAGE、BUTTON", notes = "MENU表示菜单，PAGE表示具体页面，BUTTON表示按钮")
    private String type;

    @ApiModelProperty("资源排序号")
    private Integer sequence;

    private List<AuthorityMenuVO> children;

    public static List<AuthorityMenuVO> getMenus(List<AuthorityMenuVO> bos) {
        //获取所有是父级资源的
        List<AuthorityMenuVO> parents = bos.stream()
                .filter(dto -> dto.getParent() == null)
                .sorted(Comparator.comparingInt(AuthorityMenuVO::getSequence))
                .collect(Collectors.toList());
        for (AuthorityMenuVO parent : parents) {
            parent.setChildren(getTreeChildren(parent, bos));
        }
        return parents;
    }

    private static List<AuthorityMenuVO> getTreeChildren(AuthorityMenuVO parent, List<AuthorityMenuVO> bos) {
        List<AuthorityMenuVO> list = new ArrayList<>();
        for (AuthorityMenuVO bo : bos) {
            if (parent.getId().equals(bo.getParent())) {
                bo.setChildren(getTreeChildren(bo, bos));
                list.add(bo);
            }
        }
        return list.stream().sorted(Comparator.comparingInt(AuthorityMenuVO::getSequence)).collect(Collectors.toList());
    }
}