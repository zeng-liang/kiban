package com.king.system.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.king.common.constants.enums.SexEnum;
import com.king.common.model.BaseVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import java.time.LocalDate;

/**
 * 返回给前端的实体类
 *
 * @author ZengL
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户VO")
public class LoginUserVO extends BaseVO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("账号")
    private String account;

    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("姓名拼音")
    private String pinYin;

    @ApiModelProperty("年龄")
    private Integer age;

    @ApiModelProperty("性别")
    @NotBlank(message = "性别为空")
    private SexEnum sex;

    @ApiModelProperty("生日")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birth;

    @ApiModelProperty("昵称")
    private String nickName;

    @ApiModelProperty("邮箱")
    private String email;

    @ApiModelProperty("手机")
    private String mobile;

    @ApiModelProperty("电话")
    private String phone;

    @ApiModelProperty("头像")
    private String photo;

    @ApiModelProperty("地址")
    private String address;

    @ApiModelProperty("身份证号")
    private String idCard;

    @ApiModelProperty("认证token")
    private String authorization;

}