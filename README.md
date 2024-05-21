# 基盘项目

1. master分支不做开发，只在诸如dev分支开发内容
2. 项目包含前端代码和后端代码

## 各部分介绍

### kiban-common

1. 基盘公共部分代码

### kiban-main

基盘主要的业务代码

#### poc

1. 用来做简单的验证和测试

#### generator：

1. mybatis-plus-generator 的引用和个性化，实现了converter,dto,vo,pageCondition的个性化创建
2. 对于service，entity，实现类均做了实现和简单个性化设置和优化

#### file

1. 提供了基本的minio和本地的上传和下载功能
2. 提供接口实现minio和本地的配置查询

#### system

1. 实现权限的管理和配置
2. 使用shiro和无状态token实现权限鉴权
3. 使用redis实现了token的续期

### kiban-ui

前段时间代码，使用vue
