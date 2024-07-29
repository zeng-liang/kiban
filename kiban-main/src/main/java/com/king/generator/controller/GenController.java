package com.king.generator.controller;

import com.king.common.response.Result;
import com.king.generator.dto.CodeGeneratorDTO;
import com.king.generator.util.CodeGeneratorUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @author ZengL
 * @description 代码生成器控制器
 * @since 2022/11/4
 */
@RestController
@Api(tags = "代码生成器页面")
@RequestMapping("code-gen")
public class GenController {

    @ApiOperation("代码生成器-测试")
    @GetMapping("test")
    public Result<Void> test() {
        CodeGeneratorDTO dto = new CodeGeneratorDTO();
        CodeGeneratorUtil.execute(dto);
        return Result.success();
    }

    @ApiOperation("代码生成器-新增")
    @PostMapping
    public Result<String> save(@Valid @RequestBody CodeGeneratorDTO dto) {
        CodeGeneratorUtil.execute(dto);
        return Result.build("将文件拷贝到对应的目录下，以entity、dto、vo、converter、controller的顺序修改文件的包名和导入就OK了");
    }


}
