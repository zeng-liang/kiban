SET NAMES utf8mb4;
-- 关闭外键制约
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- poc表
-- ----------------------------
create table if not exists `t_poc`
(
    `id`          bigint not null auto_increment comment '主键ID',
    `create_time` datetime(0)  default now() comment '创建日期',
    `update_time` datetime(0)  default now() comment '更新时间',
    `create_user` bigint       default null comment '创建者',
    `update_user` bigint       default null comment '更新者',
    `del_flag`    int          default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255) default null comment '备注',
    `code`        varchar(32)  default null comment '登录名',
    `name`        varchar(255) default null comment '密码（加密）',
    primary key (`id`) using btree
) engine = InnoDB comment = 'poc表';

-- ----------------------------
-- 资源权限表
-- ----------------------------
CREATE TABLE IF NOT EXISTS `t_authority`
(
    `id`          bigint      NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `create_time` datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_user` bigint               DEFAULT NULL COMMENT '创建人',
    `update_user` bigint               DEFAULT NULL COMMENT '更新人',
    `del_flag`    int                  DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)         DEFAULT NULL COMMENT '备注',
    `parent`      bigint               DEFAULT NULL COMMENT '父节点',
    `name`        varchar(32) NOT NULL COMMENT '资源名称',
    `type`        varchar(32)          DEFAULT NULL COMMENT '资源类型MENU、PAGE、BUTTON',
    `http_method` varchar(20)          DEFAULT NULL COMMENT '请求方式',
    `url`         varchar(1024)        DEFAULT NULL COMMENT 'url链接',
    `icon`        varchar(1024)        DEFAULT NULL COMMENT '图标链接',
    `sequence`    int                  DEFAULT NULL COMMENT '图标链接',
    `description` varchar(500)         DEFAULT NULL COMMENT '描述',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '资源权限表';

-- ----------------------------
-- 角色表
-- ----------------------------
CREATE TABLE IF NOT EXISTS `t_role`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_user` bigint                DEFAULT NULL COMMENT '创建人',
    `update_user` bigint                DEFAULT NULL COMMENT '更新人',
    `del_flag`    int                   DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)          DEFAULT NULL COMMENT '备注',
    `name`        varchar(100) NOT NULL COMMENT '名称',
    `type`        varchar(100)          DEFAULT NULL COMMENT '类型',
    `description` varchar(100)          DEFAULT NULL COMMENT '描述',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '角色表';

-- ----------------------------
-- 用户表
-- ----------------------------
CREATE TABLE IF NOT EXISTS `t_user`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_user` bigint                DEFAULT NULL COMMENT '创建人',
    `update_user` bigint                DEFAULT NULL COMMENT '更新人',
    `del_flag`    int                   DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)          DEFAULT NULL COMMENT '备注',
    `name`        varchar(255)          DEFAULT NULL COMMENT '姓名',
    `age`         int                   DEFAULT NULL COMMENT '年龄',
    `pin_yin`     varchar(255)          DEFAULT NULL COMMENT '拼音',
    `sex`         char(1)               DEFAULT NULL COMMENT '性别（M-男，F-女，X-未知）',
    `birth`       date                  DEFAULT NULL COMMENT '生日',
    `account`     varchar(20)  NOT NULL COMMENT '账号',
    `password`    varchar(512) NOT NULL COMMENT '密码',
    `nick_name`   varchar(20)           DEFAULT NULL COMMENT '昵称',
    `email`       varchar(100)          DEFAULT NULL COMMENT '邮箱',
    `mobile`      varchar(20)           DEFAULT NULL COMMENT '手机',
    `phone`       varchar(20)           DEFAULT NULL COMMENT '电话',
    `photo`       varchar(1024)         DEFAULT NULL COMMENT '头像地址',
    `address`     varchar(1024)         DEFAULT NULL COMMENT '地址',
    `id_card`     varchar(1024)         DEFAULT NULL COMMENT '身份证号',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '用户表';

-- ----------------------------
-- 用户组表
-- ----------------------------
CREATE TABLE IF NOT EXISTS `t_group`
(
    `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_user` bigint                DEFAULT NULL COMMENT '创建人',
    `update_user` bigint                DEFAULT NULL COMMENT '更新人',
    `del_flag`    int                   DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)          DEFAULT NULL COMMENT '备注',
    `parent`      bigint                DEFAULT 0 COMMENT '父id',
    `name`        varchar(255) NOT NULL COMMENT '用户组名',
    `code`        char(20)     NOT NULL COMMENT '用户组代码',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '用户组表';

-- ----------------------------
-- 用户组用户关系表
-- ----------------------------
CREATE TABLE IF NOT EXISTS `t_group_user`
(
    `id`          bigint   NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_user` bigint            DEFAULT NULL COMMENT '创建人',
    `update_user` bigint            DEFAULT NULL COMMENT '更新人',
    `del_flag`    int               DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)      DEFAULT NULL COMMENT '备注',
    `group_id`    bigint   NOT NULL COMMENT '用户组id',
    `user_id`     bigint   NOT NULL COMMENT '用户id',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `t_group_user_unique` (`group_id`, `user_id`)
) ENGINE = InnoDB COMMENT = '用户组用户关系表';

-- ----------------------------
-- 角色资源权限关系表
-- ----------------------------
CREATE TABLE IF NOT EXISTS `t_role_authority`
(
    `id`           bigint   NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `create_time`  datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`  datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_user`  bigint            DEFAULT NULL COMMENT '创建人',
    `update_user`  bigint            DEFAULT NULL COMMENT '更新人',
    `del_flag`     int               DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
    `remark`       varchar(255)      DEFAULT NULL COMMENT '备注',
    `role_id`      bigint   NOT NULL COMMENT '角色id',
    `authority_id` bigint   NOT NULL COMMENT '权限id',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `t_role_authority_unique` (`role_id`, `authority_id`)
) ENGINE = InnoDB COMMENT = '角色资源权限关系表';

-- ----------------------------
-- 用户角色表
-- ----------------------------
CREATE TABLE IF NOT EXISTS `t_user_role`
(
    `id`          bigint   NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_user` bigint            DEFAULT NULL COMMENT '创建人',
    `update_user` bigint            DEFAULT NULL COMMENT '更新人',
    `del_flag`    int               DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)      DEFAULT NULL COMMENT '备注',
    `user_id`     bigint   NOT NULL COMMENT '用户id',
    `role_id`     bigint   NOT NULL COMMENT '角色id',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `t_user_role_unique` (`user_id`, `role_id`)
) ENGINE = InnoDB COMMENT = '用户角色关系表';

-- ----------------------------
-- 系统日志表
-- ----------------------------
CREATE TABLE IF NOT EXISTS `t_sys_log`
(
    `id`           bigint       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `create_time`  datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`  datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
    `create_user`  bigint                DEFAULT NULL COMMENT '创建人',
    `update_user`  bigint                DEFAULT NULL COMMENT '更新人',
    `del_flag`     int                   DEFAULT 0 COMMENT '0未删除 1逻辑删除 2物理删除',
    `remark`       varchar(255)          DEFAULT NULL COMMENT '备注',
    `name`         varchar(255) NOT NULL COMMENT '接口名称',
    `url`          varchar(255) NOT NULL COMMENT '接口地址',
    `ip`           varchar(255) NOT NULL COMMENT '访问人IP',
    `user_id`      bigint       NOT NULL COMMENT '访问人id',
    `status`       varchar(255) NOT NULL COMMENT '状态',
    `execute_time` bigint       NOT NULL COMMENT '接口执行时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB COMMENT = '系统日志表';

-- ----------------------------
-- minio对象表
-- ----------------------------
create table if not exists `t_minio_object`
(
    `id`          bigint not null auto_increment comment '主键ID',
    `create_time` datetime(0)  default now() comment '创建日期',
    `update_time` datetime(0)  default now() comment '更新时间',
    `create_user` bigint       default null comment '创建者',
    `update_user` bigint       default null comment '更新者',
    `del_flag`    int          default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255) default null comment '备注',
    `bucket`      varchar(32)  default null comment '桶名称',
    `object`      varchar(255) default null comment '对象名称',
    `file_md5`    varchar(255) default null comment '文件MD5',
    `file_name`   varchar(255) default null comment '文件名称',
    `size`        bigint       default null comment '大小',
    primary key (`id`) using btree
) engine = InnoDB comment = 'minio对象表';

-- ----------------------------
-- 数据字典节点信息表
-- ----------------------------
create table if not exists `t_dictionary_type`
(
    `id`          bigint not null auto_increment comment '主键ID',
    `create_time` datetime(0)        default now() comment '创建日期',
    `update_time` datetime(0)        default now() comment '更新时间',
    `create_user` bigint             default null comment '创建者',
    `update_user` bigint             default null comment '更新者',
    `del_flag`    int                default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255)       default null comment '备注',
    `code`        varchar(32) unique default null comment '节点编码,全局编码唯一,不可编辑',
    `name`        varchar(255)       default null comment '文件名称',
    primary key (`id`) using btree
) engine = InnoDB comment = '数据字典节点信息表';

-- ----------------------------
-- 数据字典数据项表
-- ----------------------------
create table if not exists `t_dictionary_item`
(
    `id`          bigint not null auto_increment comment '主键ID',
    `create_time` datetime(0)        default now() comment '创建日期',
    `update_time` datetime(0)        default now() comment '更新时间',
    `create_user` bigint             default null comment '创建者',
    `update_user` bigint             default null comment '更新者',
    `del_flag`    int                default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255)       default null comment '备注',
    `type`        bigint not null comment '所属节点 t_dictionary_type主键',
    `code`        varchar(32) unique default null comment '节点编码,全局编码唯一,不可编辑',
    `name`        varchar(255)       default null comment '数据项名称',
    `sequence`    int                default 0 comment '排序',
    primary key (`id`) using btree
) engine = InnoDB comment = '数据字典数据项表';

SET FOREIGN_KEY_CHECKS = 1;