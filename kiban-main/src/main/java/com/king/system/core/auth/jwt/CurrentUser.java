package com.king.system.core.auth.jwt;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.collections.CollectionUtils;
import org.apache.shiro.authc.AuthenticationToken;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ZengL
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("用户Token")
public class CurrentUser implements AuthenticationToken {

    private static final long serialVersionUID = -1L;
    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("用户账户")
    private String account;

    @ApiModelProperty("用户名称")
    private String userName;

    @ApiModelProperty("角色")
    private List<String> roles;

    @ApiModelProperty("token")
    private String authorization;

    @Override
    @JsonIgnore
    public Object getPrincipal() {
        return this.authorization;
    }

    @Override
    @JsonIgnore
    public Object getCredentials() {
        return this.authorization;
    }

    public List<String> getRoles() {
        if (CollectionUtils.isEmpty(this.roles)) {
            return new ArrayList<>();
        }
        return this.roles;
    }

}
