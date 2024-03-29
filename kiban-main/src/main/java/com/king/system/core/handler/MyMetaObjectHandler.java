package com.king.system.core.handler;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.king.system.core.auth.jwt.CurrentUser;
import com.king.system.core.auth.jwt.JwtTokenUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * 配置mybatis-plus自动填充类
 */
@Slf4j
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {


    public static final String CREATE_TIME = "createTime";
    public static final String UPDATE_TIME = "updateTime";
    public static final String CREATE_USER = "createUser";
    public static final String UPDATE_USER = "updateUser";

    /**
     * 插入填充
     * 如果有就不做填充，没有才做填充
     *
     * @param metaObject 对象
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        log.info("start insert fill ......");

        if (ObjectUtil.isNull(this.getFieldValByName(CREATE_TIME, metaObject))) {
            this.setFieldValByName(CREATE_TIME, new Date(), metaObject);
        }
        if (ObjectUtil.isNull(this.getFieldValByName(UPDATE_TIME, metaObject))) {
            this.setFieldValByName(UPDATE_TIME, new Date(), metaObject);
        }

        if (ObjectUtil.isNull(this.getFieldValByName(CREATE_USER, metaObject))) {
            this.setFieldValByName(CREATE_USER, this.getCurrentUserId(), metaObject);
        }
        if (ObjectUtil.isNull(this.getFieldValByName(UPDATE_USER, metaObject))) {
            this.setFieldValByName(UPDATE_USER, this.getCurrentUserId(), metaObject);
        }
        log.info("end insert fill ......");
    }

    /**
     * 修改填充
     * 一定要覆盖更新时间和更新人
     *
     * @param metaObject 对象
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        log.info("start update fill ......");

        this.setFieldValByName(CREATE_TIME, new Date(), metaObject);
        this.setFieldValByName(UPDATE_USER, this.getCurrentUserId(), metaObject);

        log.info("end update fill ......");
    }

    /**
     * 获取当前用户id
     *
     * @return 当前用户id
     */
    private Long getCurrentUserId() {
        try {
            CurrentUser currentUser = JwtTokenUtil.getCurrentUser();
            if (ObjectUtil.isNotNull(currentUser)) {
                return currentUser.getUserId();
            }
        } catch (Exception e) {
            log.error("自动填充用户获取异常:{}", e.getMessage());
        }
        return 1L;
    }
}


