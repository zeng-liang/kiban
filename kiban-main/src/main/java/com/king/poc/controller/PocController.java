package com.king.poc.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.constants.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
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

import javax.annotation.Resource;
import javax.validation.Valid;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * @author ZengL
 * @since: 2022/11/4
 * @description:
 */
@RestController
@Api(tags = "poc页面")
@RequestMapping("poc")
public class PocController {
    @Resource
    private PocConverter pocConverter;
    @Resource
    private IPocService pocService;

    @ApiOperation("hello")
    @GetMapping("hello")
    public Result<String> getHello() {
        System.out.println("logback 访问hello");
        return Result.build("HelleController Success!");
    }

    @ApiOperation("新增")
    @PostMapping
    public Result<PocVO> save(@RequestBody PocDTO dto) {
        Poc model = this.pocConverter.toModel(dto);
        this.pocService.save(model);
        return Result.build(this.pocConverter.toVO(model));
    }

    @ApiOperation("修改")
    @PutMapping
    public Result<PocVO> update(@RequestBody PocDTO dto) {
        Poc model = this.pocConverter.toModel(dto);
        this.pocService.updateById(model);
        return Result.build(this.pocConverter.toVO(model));
    }

    @ApiOperation("删除")
    @DeleteMapping("{id}")
    public Result<Void> delete(@PathVariable long id) {
        this.pocService.removeById(id);
        return Result.build();
    }

    @ApiOperation("查询")
    @GetMapping("{id}")
    public Result<PocVO> findById(@PathVariable long id) {
        Poc model = this.pocService.getById(id);
        if (ObjectUtils.isEmpty(model)) {
            throw new KibanException(CommCode.DATA_NOT_FOUND);
        }
        return Result.build(this.pocConverter.toVO(model));
    }

    @ApiOperation("分页查询")
    @PostMapping("page")
    public Result<PageResult<PocVO>> findPage(@RequestBody @Valid final PocPageCondition condition) {
        Page<Poc> page = this.pocService.page(condition);
        List<PocVO> pocDTOList = this.pocConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(pocDTOList, page.getTotal()));
    }

    @ApiOperation("孕期预产期计算")
    @GetMapping("calculate-pregnancy")
    public Result<PregnancyVO> calculatePregnancy(@RequestParam @Valid final String lastMenstruation) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate lastMenstruationDate = LocalDate.parse(lastMenstruation, dateTimeFormatter);
        return Result.build(this.pocService.calculatePregnancy(lastMenstruationDate));
    }
}
