set names utf8mb4;
-- 关闭外键制约
set foreign_key_checks = 0;

-- ----------------------------
-- poc表
-- ----------------------------
create table if not exists `t_poc`
(
    `id`          bigint not null auto_increment comment '主键id',
    `create_time` datetime(0)  default now() comment '创建日期',
    `update_time` datetime(0)  default now() comment '更新时间',
    `create_user` bigint       default null comment '创建者',
    `update_user` bigint       default null comment '更新者',
    `del_flag`    int          default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255) default null comment '备注',
    `code`        varchar(32)  default null comment '登录名',
    `name`        varchar(255) default null comment '密码（加密）',
    primary key (`id`) using btree
) engine = innodb comment = 'poc';

-- ----------------------------
-- 资源权限表
-- ----------------------------
create table if not exists `t_authority`
(
    `id`          bigint      not null auto_increment comment '主键id',
    `create_time` datetime    not null default now() comment '创建时间',
    `update_time` datetime    not null default now() comment '更新时间',
    `create_user` bigint               default null comment '创建人',
    `update_user` bigint               default null comment '更新人',
    `del_flag`    int                  default 0 comment '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)         default null comment '备注',
    `parent`      bigint               default null comment '父节点',
    `name`        varchar(32) not null comment '资源名称',
    `type`        varchar(32)          default null comment '资源类型menu、page、button',
    `http_method` varchar(20)          default null comment '请求方式',
    `url`         varchar(1024)        default null comment 'url链接',
    `icon`        varchar(1024)        default null comment '图标链接',
    `sequence`    int                  default null comment '图标链接',
    `description` varchar(500)         default null comment '描述',
    primary key (`id`) using btree
) engine = innodb comment = '资源权限';

-- ----------------------------
-- 角色表
-- ----------------------------
create table if not exists `t_role`
(
    `id`          bigint       not null auto_increment comment '主键id',
    `create_time` datetime     not null default now() comment '创建时间',
    `update_time` datetime     not null default now() comment '更新时间',
    `create_user` bigint                default null comment '创建人',
    `update_user` bigint                default null comment '更新人',
    `del_flag`    int                   default 0 comment '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)          default null comment '备注',
    `name`        varchar(100) not null comment '名称',
    `type`        varchar(100)          default null comment '类型',
    `description` varchar(100)          default null comment '描述',
    primary key (`id`) using btree
) engine = innodb comment = '角色';

-- ----------------------------
-- 用户表
-- ----------------------------
create table if not exists `t_user`
(
    `id`          bigint       not null auto_increment comment '主键id',
    `create_time` datetime     not null default now() comment '创建时间',
    `update_time` datetime     not null default now() comment '更新时间',
    `create_user` bigint                default null comment '创建人',
    `update_user` bigint                default null comment '更新人',
    `del_flag`    int                   default 0 comment '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)          default null comment '备注',
    `name`        varchar(255)          default null comment '姓名',
    `age`         int                   default null comment '年龄',
    `pin_yin`     varchar(255)          default null comment '拼音',
    `sex`         char(1)               default null comment '性别（m-男，f-女，x-未知）',
    `birth`       date                  default null comment '生日',
    `account`     varchar(20)  not null comment '账号',
    `password`    varchar(512) not null comment '密码',
    `nick_name`   varchar(20)           default null comment '昵称',
    `email`       varchar(100)          default null comment '邮箱',
    `mobile`      varchar(20)           default null comment '手机',
    `phone`       varchar(20)           default null comment '电话',
    `photo`       varchar(1024)         default null comment '头像地址',
    `address`     varchar(1024)         default null comment '地址',
    `id_card`     varchar(1024)         default null comment '身份证号',
    primary key (`id`) using btree
) engine = innodb comment = '用户';

-- ----------------------------
-- 用户组表
-- ----------------------------
create table if not exists `t_group`
(
    `id`          bigint       not null auto_increment comment '主键id',
    `create_time` datetime     not null default now() comment '创建时间',
    `update_time` datetime     not null default now() comment '更新时间',
    `create_user` bigint                default null comment '创建人',
    `update_user` bigint                default null comment '更新人',
    `del_flag`    int                   default 0 comment '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)          default null comment '备注',
    `parent`      bigint                default 0 comment '父id',
    `name`        varchar(255) not null comment '用户组名',
    `code`        char(20)     not null comment '用户组代码',
    primary key (`id`) using btree
) engine = innodb comment = '用户组';

-- ----------------------------
-- 用户组用户关系表
-- ----------------------------
create table if not exists `t_group_user`
(
    `id`          bigint   not null auto_increment comment '主键id',
    `create_time` datetime not null default now() comment '创建时间',
    `update_time` datetime not null default now() comment '更新时间',
    `create_user` bigint            default null comment '创建人',
    `update_user` bigint            default null comment '更新人',
    `del_flag`    int               default 0 comment '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)      default null comment '备注',
    `group_id`    bigint   not null comment '用户组id',
    `user_id`     bigint   not null comment '用户id',
    primary key (`id`) using btree,
    unique key `t_group_user_unique` (`group_id`, `user_id`)
) engine = innodb comment = '用户组用户关系';

-- ----------------------------
-- 角色资源权限关系表
-- ----------------------------
create table if not exists `t_role_authority`
(
    `id`           bigint   not null auto_increment comment '主键id',
    `create_time`  datetime not null default now() comment '创建时间',
    `update_time`  datetime not null default now() comment '更新时间',
    `create_user`  bigint            default null comment '创建人',
    `update_user`  bigint            default null comment '更新人',
    `del_flag`     int               default 0 comment '0未删除 1逻辑删除 2物理删除',
    `remark`       varchar(255)      default null comment '备注',
    `role_id`      bigint   not null comment '角色id',
    `authority_id` bigint   not null comment '权限id',
    primary key (`id`) using btree,
    unique key `t_role_authority_unique` (`role_id`, `authority_id`)
) engine = innodb comment = '角色资源权限关系';

-- ----------------------------
-- 用户角色表
-- ----------------------------
create table if not exists `t_user_role`
(
    `id`          bigint   not null auto_increment comment '主键id',
    `create_time` datetime not null default now() comment '创建时间',
    `update_time` datetime not null default now() comment '更新时间',
    `create_user` bigint            default null comment '创建人',
    `update_user` bigint            default null comment '更新人',
    `del_flag`    int               default 0 comment '0未删除 1逻辑删除 2物理删除',
    `remark`      varchar(255)      default null comment '备注',
    `user_id`     bigint   not null comment '用户id',
    `role_id`     bigint   not null comment '角色id',
    primary key (`id`) using btree,
    unique key `t_user_role_unique` (`user_id`, `role_id`)
) engine = innodb comment = '用户角色关系';

-- ----------------------------
-- 系统日志表
-- ----------------------------
create table if not exists `t_sys_log`
(
    `id`           bigint       not null auto_increment comment '主键id',
    `create_time`  datetime     not null default now() comment '创建时间',
    `update_time`  datetime     not null default now() comment '更新时间',
    `create_user`  bigint                default null comment '创建人',
    `update_user`  bigint                default null comment '更新人',
    `del_flag`     int                   default 0 comment '0未删除 1逻辑删除 2物理删除',
    `remark`       varchar(255)          default null comment '备注',
    `name`         varchar(255) not null comment '接口名称',
    `url`          varchar(255) not null comment '接口地址',
    `ip`           varchar(255) not null comment '访问人ip',
    `user_id`      bigint       not null comment '访问人id',
    `status`       varchar(255) not null comment '状态',
    `execute_time` bigint       not null comment '接口执行时间',
    primary key (`id`) using btree
) engine = innodb comment = '系统日志';

-- ----------------------------
-- 文件对象表
-- ----------------------------
create table if not exists `t_file_object`
(
    `id`           bigint not null auto_increment comment '主键id',
    `create_time`  datetime(0)   default now() comment '创建日期',
    `update_time`  datetime(0)   default now() comment '更新时间',
    `create_user`  bigint        default null comment '创建者',
    `update_user`  bigint        default null comment '更新者',
    `del_flag`     int           default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`       varchar(255)  default null comment '备注',
    `file_md5`     varchar(255)  default null comment '文件md5',
    `feature_md5`  varchar(255)  default null comment '文件特征md5',
    `file_path`    varchar(1024) default null comment '文件存储路径',
    `file_name`    varchar(255)  default null comment '文件存储名称',
    `size`         bigint        default null comment '文件大小',
    `storage_type` int           default null comment '文件存储类型 1本地 2minio',
    primary key (`id`) using btree
) engine = innodb comment = '文件对象';

-- ----------------------------
-- 文件对象关系
-- ----------------------------
create table if not exists `t_file_index`
(
    `id`          bigint not null auto_increment comment '主键id',
    `create_time` datetime(0)  default now() comment '创建日期',
    `update_time` datetime(0)  default now() comment '更新时间',
    `create_user` bigint       default null comment '创建者',
    `update_user` bigint       default null comment '更新者',
    `del_flag`    int          default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255) default null comment '备注',
    `table_name`  varchar(255) default null comment '引用的表名称',
    `table_id`    bigint       default null comment '引用的表id',
    `file_id`     bigint       default null comment '对应的文件id',
    primary key (`id`) using btree
) engine = innodb comment = '文件对象关系';

-- ----------------------------
-- 文件分片
-- ----------------------------
create table if not exists `t_file_sharding`
(
    `id`          bigint not null auto_increment comment '主键id',
    `create_time` datetime(0)   default now() comment '创建日期',
    `update_time` datetime(0)   default now() comment '更新时间',
    `create_user` bigint        default null comment '创建者',
    `update_user` bigint        default null comment '更新者',
    `del_flag`    int           default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255)  default null comment '备注',
    `chunk`       int           default null comment '分片索引',
    `chunks`      int           default null comment '分片总数',
    `position`    bigint        default null comment '从哪个坐标开始写入',
    `file_md5`    varchar(128)  default null comment '分片MD5',
    `feature_md5` varchar(128)  default null comment '文件特征md5，总MD5',
    `filePath`    varchar(1024) default null comment '分片存储路径',
    `size`        bigint        default null comment '当前分片大小',
    `storageType` int           default null comment '文件存储类型 1本地 2minio',
    primary key (`id`) using btree
) engine = innodb comment = '文件分片';

-- ----------------------------
-- 数据字典节点信息表
-- ----------------------------
create table if not exists `t_dictionary_type`
(
    `id`          bigint not null auto_increment comment '主键id',
    `create_time` datetime(0)        default now() comment '创建日期',
    `update_time` datetime(0)        default now() comment '更新时间',
    `create_user` bigint             default null comment '创建者',
    `update_user` bigint             default null comment '更新者',
    `del_flag`    int                default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255)       default null comment '备注',
    `parent`      bigint             default null comment '父节点',
    `code`        varchar(32) unique default null comment '节点编码,全局编码唯一,不可编辑',
    `name`        varchar(255)       default null comment '数据节点名称',
    primary key (`id`) using btree
) engine = innodb comment = '数据字典节点信息';

-- ----------------------------
-- 数据字典数据项表
-- ----------------------------
create table if not exists `t_dictionary_item`
(
    `id`          bigint not null auto_increment comment '主键id',
    `create_time` datetime(0)  default now() comment '创建日期',
    `update_time` datetime(0)  default now() comment '更新时间',
    `create_user` bigint       default null comment '创建者',
    `update_user` bigint       default null comment '更新者',
    `del_flag`    int          default 0 comment '是否删除 0 未删除 1已删除 2物理删除',
    `remark`      varchar(255) default null comment '备注',
    `parent`      bigint       default null comment '父节点',
    `type`        bigint not null comment '所属节点t_dictionary_type主键',
    `code`        varchar(32)  default null comment '节点编码,同类型下唯一,不可编辑',
    `name`        varchar(255) default null comment '数据项名称',
    `sequence`    int          default 0 comment '排序',
    primary key (`id`) using btree
) engine = innodb comment = '数据字典数据项';

set foreign_key_checks = 1;
