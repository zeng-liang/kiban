package com.king.common.model;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

/**
 * @author ZengL
 * @since: 2022/7/5
 */
@Data
@ToString
public class BasePageCondition implements Serializable {
    private static final long serialVersionUID = -1L;

    @ApiModelProperty("当前页面数据量")
    private int pageSize = 10;

    @ApiModelProperty("当前页码")
    private int pageNum = 1;

    @ApiModelProperty("排序字段")
    private String field = "updateTime";

    @ApiModelProperty("排序规则，asc升序，desc降序")
    private String order = "desc";
}
