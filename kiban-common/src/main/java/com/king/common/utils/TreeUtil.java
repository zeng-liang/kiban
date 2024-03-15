package com.king.common.utils;

import com.king.common.model.TreeNode;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ZengL
 * @since: 2024/1/25
 * @description: 树构建工具
 */
public class TreeUtil {
    /**
     * 构建树结构
     *
     * @param treeNodeList 节点列表
     * @return 树结构
     */
    public static <T> List<TreeNode<T>> buildTree(List<TreeNode<T>> treeNodeList) {
        // 形成的树形结构集合
        List<TreeNode<T>> list = new ArrayList<>();
        // 对当前的节点进行循环遍历
        for (TreeNode<T> item : treeNodeList) {
            // 获取到顶级节点
            if (item.isParent()) {
                // 获取顶级节点下一层的子节点
                TreeNode<T> children = findChildren(item, treeNodeList);
                list.add(children);
            }
        }
        // 形成节点树返回
        return list;
    }

    /**
     * 查询子节点数据
     *
     * @param treeNode     当前节点
     * @param treeNodeList 节点列表
     * @return 子节点数据
     */
    public static <T> TreeNode<T> findChildren(TreeNode<T> treeNode, List<TreeNode<T>> treeNodeList) {
        // 遍历所有的节点列表
        for (TreeNode<T> item : treeNodeList) {
            // 如果当前对象的id等于循环中对象的parentId相等，说明遍历中的这个对象是当前部门对象的子部门
            if (treeNode.getId().equals(item.getParentId())) {
                // 递归调用自己的方法，查询子节点
                treeNode.getChildren().add(findChildren(item, treeNodeList));
            }
        }
        return treeNode;
    }

}
