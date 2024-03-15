package com.king.minio.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.response.Result;
import com.king.minio.converter.MinioObjectConverter;
import com.king.minio.domain.entity.MinioObject;
import com.king.minio.domain.service.IMinioObjectService;
import com.king.minio.dto.MinioObjectDTO;
import com.king.minio.dto.MinioObjectPageCondition;
import com.king.minio.utils.MinioUtil;
import com.king.minio.vo.MinioObjectVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

/**
 * @author ZengL
 * @since: 2022/11/4
 * @description: poc测试
 */
@Slf4j
@RestController
@Api(tags = "Minio测试接口")
@RequestMapping("minio")
public class MinioController {
    @Resource
    private MinioUtil minioUtil;
    @Value("${minio.bucketName}")
    private String bucketName;
    @Resource
    private IMinioObjectService minioObjectService;
    @Resource
    private MinioObjectConverter minioObjectConverter;

    @ApiOperation("Minio上传")
    @PostMapping("upload")
    public Result<Object> upload(@RequestParam("files") List<MultipartFile> files) throws Exception {
        long l = System.currentTimeMillis();
        List<String> upload = this.minioUtil.upload("/prefix/", files);
        long l1 = System.currentTimeMillis();
        return Result.build(upload + "|" + (l1 - l));
    }

    @ApiOperation("Minio检索")
    @GetMapping("list")
    public Result<List<MinioObjectDTO>> list() {
        List<MinioObjectDTO> dtoList = this.minioUtil.listObjects(this.bucketName, null);
        return Result.build(dtoList);
    }

    @ApiOperation("Minio下载")
    @GetMapping("download")
    public Result<String> download(@RequestParam String objects) throws Exception {
        this.minioUtil.downloadLocal(objects);
        return Result.build();
    }

    @ApiOperation("Minio下载Zip")
    @GetMapping("zipDownload")
    public Result<String> downloadZip(@RequestParam List<String> objects) throws Exception {
        this.minioUtil.downloadLocalZip(objects);
        return Result.build();
    }

    @ApiOperation("Minio删除")
    @DeleteMapping("delete")
    public Result<Void> delete(@RequestParam List<String> objects) throws Exception {
        this.minioUtil.removeObjects(this.bucketName, objects);
        return Result.build();
    }

    @ApiOperation("分页查询")
    @PostMapping("page")
    public Result<List<MinioObjectVO>> findPage(@RequestBody @Valid final MinioObjectPageCondition condition) {
        Page<MinioObject> page = this.minioObjectService.page(condition);
        List<MinioObjectVO> dictionaryItemBOList = this.minioObjectConverter.toListVO(page.getRecords());
        return Result.build(dictionaryItemBOList);
    }

}

