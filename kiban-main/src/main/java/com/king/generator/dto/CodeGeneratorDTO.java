package com.king.generator.dto;

import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

import static com.king.common.constants.CommonConstant.COMMA;
import static com.king.common.constants.CommonConstant.SLASH;

/**
 * @author: ZengL
 * @since: 2024/2/23
 * @description: 代码生成器参数
 */
@Data
@AllArgsConstructor
public class CodeGeneratorDTO {

    private static final String URL = "localhost";
    private static final String PORT = "3306";
    private static final String NAME = "kiban";
    private static final String USER = "root";
    private static final String PASSWORD = "root";
    private static final List<String> TABLES = new ArrayList<>();
    private static final String TABLE_PREFIX = "t_";
    private static final String AUTHOR = "ZengL";
    private static final boolean FILE_OVERRIDE = true;
    private static final boolean ENABLE_SWAGGER = true;
    private static final boolean OPEN_DIR = true;
    private static final String OUTPUT_DIR = "D:\\kiban";
    private static final String PARENT_PACKAGE = "com.king";
    private static final String ENTITY_PATH = "domain.entity";
    private static final String DOMAIN_PATH = "domain.mapper";
    private static final String SERVICE_PATH = "domain.service";
    private static final String SERVICE_IMPL_PATH = "domain.service.impl";
    private static final String JAVA_SUB_PATH = "/src/main/java";
    private static final String MAPPER_XML_SUB_PATH = "/src/main/resources/mapper";
    private static final String DTO_PATH = "/dto/DTO.java";
    private static final String VO_PATH = "/vo/VO.java";
    private static final String PAGE_CONDITION_PATH = "/dto/page/PageCondition.java";
    private static final String CONVERTER_PATH = "/converter/Converter.java";

    @ApiModelProperty(value = "数据库地址IP eg:127.0.0.1", required = true)
    @NotBlank(message = "数据库地址IP不能为空")
    private String url;

    @ApiModelProperty(value = "数据库端口 eg:3306", required = true)
    @NotBlank(message = "数据库端口不能为空")
    private String port;

    @ApiModelProperty(value = "数据库名称 eg:kiban", required = true)
    @NotBlank(message = "数据库名称不能为空")
    private String name;

    @ApiModelProperty(value = "数据库登陆用户 eg:root", required = true)
    @NotBlank(message = "数据库登陆用户不能为空")
    private String user;

    @ApiModelProperty(value = "数据库登陆密码 eg:root", required = true)
    @NotBlank(message = "数据库登陆密码不能为空")
    private String password;

    @ApiModelProperty("选择数据库表名称 为空创建所有的表，不为空则固定表生成")
    private List<String> tables;

    @ApiModelProperty("数据库表前缀 eg:t_")
    private String tablePrefix;

    @ApiModelProperty("作者 eg:ZengL")
    private String author;

    @ApiModelProperty("生成文件时候否覆盖 eg:true")
    private Boolean fileOverride;

    @ApiModelProperty("是否开启swagger eg:true")
    private Boolean enableSwagger;

    @ApiModelProperty("生成后是否打开目录 eg:true")
    private Boolean openDir;

    @ApiModelProperty(value = "输出的目录绝对目录 eg:/kiban", required = true)
    @NotBlank(message = "输出的目录绝对目录不能为空")
    private String outputDir;

    @ApiModelProperty(value = "生成文件的父包 eg:com.king")
    private String parentPackage;

    @ApiModelProperty("entity目录 eg:domain.entity")
    private String entityPath;

    @ApiModelProperty("mapper目录 eg:domain.mapper")
    private String mapperPath;

    @ApiModelProperty("service目录 eg:domain.service")
    private String servicePath;

    @ApiModelProperty("serviceImpl目录 eg:domain.service.impl")
    private String serviceImplPath;

    @ApiModelProperty("java文件子目录 eg:/src/main/java")
    private String javaSubPath;

    @ApiModelProperty("xml文件子目录 eg:/src/main/resources/mapper")
    private String mapperXmlSubPath;

    @ApiModelProperty("dto目录 eg:/dto/DTO.java")
    private String dtoPath;

    @ApiModelProperty("vo目录 eg:/vo/VO.java")
    private String voPath;

    @ApiModelProperty("pageCondition目录 eg:/dto/page/PageCondition.java")
    private String pageConditionPath;

    @ApiModelProperty("converter目录 eg:/converter/Converter.java")
    private String converterPath;

    public CodeGeneratorDTO() {
        this.url = URL;
        this.port = PORT;
        this.name = NAME;
        this.user = USER;
        this.password = PASSWORD;
        this.tables = TABLES;
        this.tablePrefix = TABLE_PREFIX;
        this.author = AUTHOR;
        this.fileOverride = FILE_OVERRIDE;
        this.enableSwagger = ENABLE_SWAGGER;
        this.openDir = OPEN_DIR;
        this.outputDir = OUTPUT_DIR;
        this.parentPackage = PARENT_PACKAGE;
        this.entityPath = ENTITY_PATH;
        this.mapperPath = DOMAIN_PATH;
        this.servicePath = SERVICE_PATH;
        this.serviceImplPath = SERVICE_IMPL_PATH;
        this.javaSubPath = JAVA_SUB_PATH;
        this.mapperXmlSubPath = MAPPER_XML_SUB_PATH;
        this.dtoPath = DTO_PATH;
        this.voPath = VO_PATH;
        this.pageConditionPath = PAGE_CONDITION_PATH;
        this.converterPath = CONVERTER_PATH;
    }

    public String getDtoPath() {
        return this.getOutputDir() + this.getJavaSubPath() + converterDot(this.getParentPackage()) + (StringUtils.isNotBlank(this.dtoPath) ? this.dtoPath : DTO_PATH);
    }

    public String getVoPath() {
        return this.getOutputDir() + this.getJavaSubPath() + converterDot(this.getParentPackage()) + (StringUtils.isNotBlank(this.voPath) ? this.voPath : VO_PATH);
    }

    public String getPageConditionPath() {
        return this.getOutputDir() + this.getJavaSubPath() + converterDot(this.getParentPackage()) + (StringUtils.isNotBlank(this.pageConditionPath) ? this.pageConditionPath : PAGE_CONDITION_PATH);
    }

    public String getConverterPath() {
        return this.getOutputDir() + this.getJavaSubPath() + converterDot(this.getParentPackage()) + (StringUtils.isNotBlank(this.converterPath) ? this.converterPath : CONVERTER_PATH);
    }

    public String getEntityPath() {
        if (StringUtils.isNotBlank(this.entityPath)) {
            return this.entityPath;
        }
        return ENTITY_PATH;
    }

    public String getMapperPath() {
        if (StringUtils.isNotBlank(this.mapperPath)) {
            return this.mapperPath;
        }
        return DOMAIN_PATH;
    }

    public String getServicePath() {
        if (StringUtils.isNotBlank(this.servicePath)) {
            return this.servicePath;
        }
        return SERVICE_PATH;
    }

    public String getServiceImplPath() {
        if (StringUtils.isNotBlank(this.serviceImplPath)) {
            return this.serviceImplPath;
        }
        return SERVICE_IMPL_PATH;
    }

    public String getJavaSubPath() {
        if (StringUtils.isNotBlank(this.javaSubPath)) {
            return this.javaSubPath;
        }
        return JAVA_SUB_PATH;
    }

    public String getMapperXmlSubPath() {
        if (StringUtils.isNotBlank(this.mapperXmlSubPath)) {
            return this.mapperXmlSubPath;
        }
        return MAPPER_XML_SUB_PATH;
    }

    public String getAuthor() {
        if (StringUtils.isNotBlank(this.author)) {
            return this.author;
        }
        return AUTHOR;
    }

    public Boolean getFileOverride() {
        if (ObjectUtil.isNotNull(this.fileOverride)) {
            return this.fileOverride;
        }
        return FILE_OVERRIDE;
    }

    public Boolean getEnableSwagger() {
        if (ObjectUtil.isNotNull(this.enableSwagger)) {
            return this.enableSwagger;
        }
        return ENABLE_SWAGGER;
    }

    public Boolean getOpenDir() {
        if (ObjectUtil.isNotNull(this.openDir)) {
            return this.openDir;
        }
        return OPEN_DIR;
    }

    public String parentPackage() {
        if (ObjectUtil.isNotNull(this.parentPackage)) {
            return this.parentPackage;
        }
        return PARENT_PACKAGE;
    }

    /**
     * path转换点转换成杠
     *
     * @param path path
     * @return 转换后的结果
     */
    private static String converterDot(String path) {
        if (!path.startsWith(SLASH)) {
            path = SLASH + path;
        }
        return path.replace(COMMA, SLASH);
    }
}
