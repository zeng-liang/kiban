package com.king.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.king.common.constants.enums.SexEnum;
import com.king.common.model.MybatisBaseEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 用户表
 *
 * @author ZengL
 * @since 2020-04-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_user")
public class User extends MybatisBaseEntity {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("姓名")
    @TableField("name")
    private String name;

    @ApiModelProperty("年龄")
    @TableField("age")
    private Integer age;

    @ApiModelProperty("拼音")
    @TableField("pin_yin")
    private String pinYin;

    @ApiModelProperty("性别")
    @TableField("sex")
    private SexEnum sex;

    @ApiModelProperty("生日")
    @TableField("birth")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birth;

    @ApiModelProperty("账户")
    @TableField("account")
    private String account;

    @ApiModelProperty("密码")
    @TableField("password")
    private String password;

    @ApiModelProperty("昵称")
    @TableField("nick_name")
    private String nickName;

    @ApiModelProperty("邮箱")
    @TableField("email")
    private String email;

    @ApiModelProperty("手机")
    @TableField("mobile")
    private String mobile;

    @ApiModelProperty("电话")
    @TableField("phone")
    private String phone;

    @ApiModelProperty("头像")
    @TableField("photo")
    private String photo;

    @ApiModelProperty("地址")
    @TableField("address")
    private String address;

    @ApiModelProperty("身份证号")
    @TableField("id_card")
    private String idCard;

}
