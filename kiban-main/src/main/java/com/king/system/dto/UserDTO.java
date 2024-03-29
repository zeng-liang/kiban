package com.king.system.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.king.common.constants.RegexConstant;
import com.king.common.model.BaseDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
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
@ApiModel("用户DTO")
public class UserDTO extends BaseDTO {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty(value = "账号", required = true)
    @NotBlank(message = "账号不能为空")
    @Length(min = 4, max = 20, message = "账号长度不合法4-20位")
    @Pattern(regexp = RegexConstant.REGEX_USERNAME, message = "用户名格式有误 取值范围为a-z,A-Z,0-9,_,汉字，不能以_结尾")
    private String account;

    @ApiModelProperty(value = "密码", notes = "默认密码是账户+123456")
    private String password;

    @ApiModelProperty(value = "姓名", required = true)
    @NotBlank(message = "姓名不能为空")
    @Length(min = 1, max = 20, message = "姓名长度不合法")
    private String name;

    @ApiModelProperty("姓名拼音")
    private String pinYin;

    @ApiModelProperty(value = "年龄", required = true)
    @NotNull(message = "年龄不能为空")
    @Range(min = 1, max = 100, message = "年龄大小不合法")
    private Integer age;

    @ApiModelProperty(value = "性别", required = true)
    @NotNull(message = "性别为空")
    @Pattern(regexp = RegexConstant.REGEX_SEX, message = "性别有误")
    private String sex;

    @ApiModelProperty(value = "生日", required = true)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "生日为空")
    private LocalDate birth;

    @ApiModelProperty("昵称")
    private String nickName;

    @ApiModelProperty("邮箱")
    @Email(message = "邮箱格式有误")
    private String email;

    @ApiModelProperty("手机")
    @Pattern(regexp = RegexConstant.REGEX_MOBILE_SIMPLE, message = "手机格式有误")
    private String mobile;

    @ApiModelProperty("电话")
    @Pattern(regexp = RegexConstant.REGEX_TEL, message = "电话格式有误 例：0400-88888888")
    private String phone;

    @ApiModelProperty("头像")
    private String photo;

    @ApiModelProperty("地址")
    private String address;

    @ApiModelProperty("身份证号")
    private String idCard;


}