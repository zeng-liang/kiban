package com.king.poc.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.common.utils.AESUtil;
import com.king.poc.converter.PocConverter;
import com.king.poc.domain.entity.Poc;
import com.king.poc.domain.service.IPocService;
import com.king.poc.dto.PocDTO;
import com.king.poc.dto.PocPageCondition;
import com.king.poc.vo.PocVO;
import com.king.poc.vo.PregnancyVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriUtils;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * @author ZengL
 * @description poc控制器
 * @since 2022/11/4
 */
@RestController
@Api(tags = "poc页面")
@RequestMapping("poc")
public class PocController {
    @Resource
    private PocConverter pocConverter;
    @Resource
    private IPocService pocService;

    @ApiOperation("poc-hello")
    @GetMapping("hello")
    public Result<String> getHello() {
        System.out.println("logback 访问hello");
        return Result.build("HelleController Success!");
    }

    @ApiOperation("poc-新增")
    @PostMapping
    public Result<PocVO> save(@RequestBody PocDTO dto) {
        Poc model = this.pocConverter.toModel(dto);
        this.pocService.save(model);
        return Result.build(this.pocConverter.toVO(model));
    }

    @ApiOperation("poc-修改")
    @PutMapping
    public Result<PocVO> update(@RequestBody PocDTO dto) {
        Poc model = this.pocConverter.toModel(dto);
        this.pocService.updateById(model);
        return Result.build(this.pocConverter.toVO(model));
    }

    @ApiOperation("poc-删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.pocService.removeById(id);
        return Result.success();
    }

    @ApiOperation("poc-查询")
    @GetMapping("{id}")
    public Result<PocVO> findById(@PathVariable long id) {
        Poc model = this.pocService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.pocConverter.toVO(model));
    }

    @ApiOperation("poc-分页查询")
    @PostMapping("page")
    public Result<PageResult<PocVO>> findPage(@RequestBody @Valid final PocPageCondition condition) {
        Page<Poc> page = this.pocService.page(condition);
        List<PocVO> pocDTOList = this.pocConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(pocDTOList, page.getTotal()));
    }

    @ApiOperation("poc-文件解密")
    @PostMapping("/decrypt")
    public Result<Void> decrypt(HttpServletResponse response, @RequestParam("file") MultipartFile file, @RequestParam("type") Integer type) throws Exception {
        String inputFile = "D:\\test\\abc基本信息.txt";
        if (type.equals(1)) {
            AESUtil.decryptFile(inputFile, "D:\\test\\abc基本信息111.txt", null);
        } else if (type.equals(2)) {
            response.reset();
            response.addHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + UriUtils.encode("fileNameabc基本信息", "UTF-8") + "\"");
            AESUtil.decryptFile(inputFile, response.getOutputStream(), null);
        } else if (type.equals(3)) {
            AESUtil.decryptFile(file.getInputStream(), "D:\\test\\abc基本信息333.txt", null);
        } else if (type.equals(4)) {
            response.reset();
            response.addHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + UriUtils.encode("fileNameabc基本信息", "UTF-8") + "\"");
            AESUtil.decryptFile(file.getInputStream(), response.getOutputStream(), null);
        }
        return Result.success();
    }

    @ApiOperation("poc-文件加密")
    @PostMapping("/encrypt")
    public Result<Void> encrypt(HttpServletResponse response, @RequestParam("file") MultipartFile file, @RequestParam("type") Integer type) throws Exception {
        String inputFile = "C:\\00_Work\\00_WorkSpace\\基本信息 - 副本.txt";
        if (type.equals(1)) {
            AESUtil.encryptFile(inputFile, "D:\\test\\enc基本信息111.txt", null);
        } else if (type.equals(2)) {
            response.reset();
            response.addHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + UriUtils.encode("fileNameabc基本信息", "UTF-8") + "\"");
            AESUtil.encryptFile(inputFile, response.getOutputStream(), null);
        } else if (type.equals(3)) {
            AESUtil.encryptFile(file.getInputStream(), "D:\\test\\enc基本信息333.txt", null);
        } else if (type.equals(4)) {
            response.reset();
            response.addHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + UriUtils.encode("fileNameabc基本信息", "UTF-8") + "\"");
            AESUtil.encryptFile(file.getInputStream(), response.getOutputStream(), null);
        }
        return Result.success();
    }

    @ApiOperation("poc-孕期预产期计算")
    @GetMapping("calculate-pregnancy")
    public Result<PregnancyVO> calculatePregnancy(@RequestParam @Valid final String lastMenstruation) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate lastMenstruationDate = LocalDate.parse(lastMenstruation, dateTimeFormatter);
        return Result.build(this.pocService.calculatePregnancy(lastMenstruationDate));
    }
}
