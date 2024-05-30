package com.king.generator.lib;

import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import org.apache.commons.io.FilenameUtils;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.Map;

/**
 * 对自定义的类处理，即other里生成的类
 *
 * @author ZengL
 */
public class EnhanceFreemarkerTemplateEngine extends FreemarkerTemplateEngine {

    @Override
    protected void outputCustomFile(Map<String, String> customFile, TableInfo tableInfo, @NotNull Map<String, Object> objectMap) {

        // objectMap 里的key可以在ftl文件中直接引用
        // https://copyfuture.com/blogs-details/20210404114118659h
        String entityName = tableInfo.getEntityName();
        customFile.forEach((key, value) -> {
            // 拼接路径
            String path = FilenameUtils.getFullPath(key);
            String name = FilenameUtils.getName(key);
            String fileName = String.format(path + entityName + "%s", name);
            this.outputFile(new File(fileName), objectMap, value, true);
        });
    }

}
