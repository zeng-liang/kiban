package com.king.common.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 分页查询响应结果
 *
 * @author ZengL
 * @description 分页结果
 * @since 2022/11/4
 */
@Data
@Accessors(chain = true)
@ApiModel("分页查询响应结果")
public class PageResult<T> {

    @ApiModelProperty("总数量")
    private long total;

    @ApiModelProperty("数据列表")
    private List<T> data;

    public PageResult() {

    }

    /**
     * 分页
     *
     * @param list  列表数据
     * @param total 总记录数
     */
    public PageResult(List<T> list, long total) {
        this.data = list;
        this.total = total;
    }

}
