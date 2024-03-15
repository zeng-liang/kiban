package com.king.common.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 返回的实体类对象
 *
 * @author ZengL
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TreeNode<T> {
    /**
     * 节点名称
     */
    private String name;
    /**
     * 节点ID
     */
    private String id;
    /**
     * 父节点ID：顶级节点为0或者是空
     */
    private String parentId;
    /**
     * 节点属性
     * 做一些扩展
     */
    private Map<String, Object> attributes;
    /**
     * 子节点
     * 本质其实就是自己这个实体类对象
     */
    private List<TreeNode<T>> children = new ArrayList<>();

    @JsonIgnore
    public boolean isParent() {
        return StringUtils.isBlank(this.id) || "0".equals(this.id);
    }
}


