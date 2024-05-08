package com.king.common.utils;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author: ZengL
 * @description 分页工具
 * @since 2023/2/10
 */
@Getter
@Setter
public class PageUtil<T> implements Serializable {

    private static final long serialVersionUID = -1L;

    /**
     * 分页函数
     *
     * @param currentPage 当前页数
     * @param pageSize    每一页的数据条数
     * @param list        要进行分页的数据列表
     * @return 当前页要展示的数据
     * @author pochettino
     */
    public static <T> Page<T> getPages(Integer currentPage, Integer pageSize, List<T> list) {
        Page<T> page = new Page<>();
        if (list == null) {
            return page;
        }
        int size = list.size();
        if (pageSize > size) {
            pageSize = size;
        }
        if (pageSize != 0) {
            int maxPage = size % pageSize == 0 ? size / pageSize : size / pageSize + 1;
            if (currentPage > maxPage) {
                currentPage = maxPage;
            }
        }
        int curIdx = currentPage > 1 ? (currentPage - 1) * pageSize : 0;
        List<T> pageList = new ArrayList<>();
        for (int i = 0; i < pageSize && curIdx + i < size; i++) {
            pageList.add(list.get(curIdx + i));
        }
        page.setCurrent(currentPage).setSize(pageSize).setTotal(list.size()).setRecords(pageList);
        return page;
    }
}
