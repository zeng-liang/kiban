package com.king.generator.lib;

import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.Map;

import static com.king.common.constants.ComConstant.SLASH;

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
        String otherPath = this.getPathInfo(OutputFile.other);
        customFile.forEach((key, value) -> {
            // 拼接路径
            int index = key.lastIndexOf(SLASH);
            String path = key.substring(0, index);
            String name = key.substring(index + 1);
            String fileName = String.format(path + File.separator + entityName + "%s", name);
            System.out.println(fileName);
            this.outputFile(new File(fileName), objectMap, value, true);
        });
    }

}
