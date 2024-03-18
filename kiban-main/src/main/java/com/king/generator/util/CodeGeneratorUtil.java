package com.king.generator.util;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.king.generator.dto.CodeGeneratorDTO;
import com.king.generator.lib.EnhanceFreemarkerTemplateEngine;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * https://baomidou.com/pages/779a6e/ 新
 * <p>
 * https://baomidou.com/pages/d357af/ 旧（参数详解）
 * <p>
 * 自定义模板有哪些可用参数？Github (opens new window)AbstractTemplateEngine 类中方法 getObjectMap 返回 objectMap 的所有值都可用。
 *
 * @author ZengL
 */
@Slf4j
public class CodeGeneratorUtil {

    private static final String JDBC_FORMAT = "jdbc:mysql://%s:%s/%s?useUnicode=true&characterEncoding=utf8&zeroDateTimeBehavior=convertToNull&useSSL=false&serverTimezone=Asia/Shanghai";

    public static void execute(CodeGeneratorDTO dto) {
        // 定位
        String finalProjectPath = dto.getOutputDir();
        log.info("生成目录={}" + finalProjectPath);

        // 执行
        FastAutoGenerator
                .create(String.format(JDBC_FORMAT, dto.getUrl(), dto.getPort(), dto.getName()), dto.getUser(), dto.getPassword())

                .globalConfig(builder -> {
                    // 设置作者
                    builder.author(dto.getAuthor());
                    // 生成文件是否覆盖
                    if (dto.getFileOverride()) {
                        builder.fileOverride();
                    }
                    // 开启 swagger 模式
                    if (dto.getEnableSwagger()) {
                        builder.enableSwagger();
                    }
                    // 禁止打开输出目录
                    if (!dto.getOpenDir()) {
                        builder.disableOpenDir();
                    }
                    // 指定输出目录
                    builder.outputDir(finalProjectPath + "/src/main/java");
                })

                .packageConfig(builder -> {
                    // 设置父包名
                    builder.parent(dto.getParentPackage());
                    // 设置实体类生成目录
                    builder.entity(dto.getEntityPath());
                    // 设置mapper类生成目录
                    builder.mapper(dto.getMapperPath());
                    // 设置服务类生成目录
                    builder.service(dto.getServicePath());
                    // 设置实现类生成目录
                    builder.serviceImpl(dto.getServiceImplPath());
                    // 设置mapper的xml生成目录
                    builder.pathInfo(Collections.singletonMap(OutputFile.xml, finalProjectPath + dto.getMapperXmlSubPath()));
                })

                .strategyConfig(builder -> {
                    // 设置需要生成的表名
                    builder.addInclude(dto.getTables());
                    // 设置过滤表前缀
                    builder.addTablePrefix(dto.getTablePrefix());
                    // 实体类配置
                    builder.entityBuilder().enableLombok().enableTableFieldAnnotation();
                    // controller配置
                    builder.controllerBuilder().enableRestStyle();
                })

                .injectionConfig(consumer -> {
                    Map<String, String> customFile = new HashMap<>(16);
                    // DTO 下面的key会作为类名后缀，进而生成新类，在处理配置中做了处理，然后有了固定的目录
                    customFile.put(dto.getDtoPath(), "templates/other/dto.java.ftl");
                    customFile.put(dto.getPageConditionPath(), "templates/other/pageCondition.java.ftl");
                    customFile.put(dto.getVoPath(), "templates/other/vo.java.ftl");
                    customFile.put(dto.getConverterPath(), "templates/other/converter.java.ftl");
                    consumer.customFile(customFile);
                })

                // EnhanceFreemarkerTemplateEngine 里主要重写对自定义类的处理 如vo dto convert等
                .templateEngine(new EnhanceFreemarkerTemplateEngine()).execute();
    }


    public static void main(String[] args) {
        execute(new CodeGeneratorDTO());
    }
}
