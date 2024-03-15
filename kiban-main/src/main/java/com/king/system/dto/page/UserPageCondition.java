package com.king.system.dto.page;

import com.king.common.model.BasePageCondition;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author ZengL
 * @since: 2023/11/1
 * @description: 用户分页查询条件
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ApiModel("用户分页查询条件")
public class UserPageCondition extends BasePageCondition {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("登录名")
    private String userName;

    @ApiModelProperty("真实姓名")
    private String displayName;

    @ApiModelProperty("性别")
    private String gender;

    @ApiModelProperty("电话")
    private String phoneNumber;

    @ApiModelProperty("手机")
    private String mobileNumber;

    @ApiModelProperty("邮箱")
    private String email;

    @ApiModelProperty("工号")
    private String employeeId;

    @ApiModelProperty("身份证号")
    private String idCard;

    @ApiModelProperty("地址")
    private String address;

}
