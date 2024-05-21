package com.king.file.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.king.common.response.PageResult;
import com.king.common.response.Result;
import com.king.file.converter.FileObjectConverter;
import com.king.file.domain.entity.FileObject;
import com.king.file.domain.service.IFileExportService;
import com.king.file.domain.service.IFileObjectService;
import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.MulFileDownloadDTO;
import com.king.file.dto.page.FileObjectPageCondition;
import com.king.file.vo.DemoExport;
import com.king.file.vo.FileObjectVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * 文件对象前端控制器
 *
 * @author ZengL
 * @description 文件对象前端控制器
 * @since 2024-05-08
 */
@RestController
@Api(tags = "文件对象页面")
@RequestMapping("/file-object")
public class FileObjectController {

    @Resource
    private IFileObjectService fileObjectService;
    @Resource
    private FileObjectConverter fileObjectConverter;
    @Resource
    private IFileExportService fileExportService;

    @ApiOperation("文件对象-上传")
    @PostMapping("upload")
    public Result<FileObjectVO> upload(MultipartFile file, String featureMd5) {
        FileObject model = this.fileObjectService.upload(file, featureMd5);
        return Result.build(this.fileObjectConverter.toVO(model));
    }

    @ApiOperation("文件对象-下载校验")
    @GetMapping("download-check")
    public Result<Boolean> downloadCheck(@RequestParam Long id) {
        return Result.build(this.fileObjectService.downloadCheck(id));
    }

    @ApiOperation("文件对象-下载")
    @PostMapping("download")
    public void download(FileInfoDTO fileInfoDTO, HttpServletResponse response) {
        this.fileObjectService.download(fileInfoDTO, response);
    }

    @ApiOperation("文件对象-多文件下载校验")
    @GetMapping("mul-download-check")
    public Result<Boolean> mulDownloadCheck(@RequestParam List<Long> ids) {
        return Result.build(this.fileObjectService.mulDownloadCheck(ids));
    }

    @ApiOperation("文件对象-多文件下载")
    @PostMapping("mul-download")
    public void mulDownload(@RequestBody MulFileDownloadDTO mulFileDownloadDTO, HttpServletResponse response) {
        this.fileObjectService.mulDownload(mulFileDownloadDTO, response);
    }

    @ApiOperation("文件对象-批量删除")
    @PostMapping("del")
    public Result<Void> deleteBatch(@RequestBody List<FileInfoDTO> deleteInfo) {
        this.fileObjectService.delete(deleteInfo);
        return Result.build();
    }

    @ApiOperation("文件对象-查询")
    @GetMapping("{id}")
    public Result<FileObjectVO> findOne(@PathVariable Long id) {
        FileObject model = this.fileObjectService.getById(id);
        return Result.build(this.fileObjectConverter.toVO(model));
    }

    @ApiOperation("文件对象-查询所有")
    @GetMapping
    public Result<List<FileObjectVO>> findAll() {
        List<FileObject> models = this.fileObjectService.list();
        return Result.build(this.fileObjectConverter.toListVO(models));
    }

    @ApiOperation("文件对象-分页查询")
    @PostMapping("page")
    public Result<PageResult<FileObjectVO>> findPage(@Valid @RequestBody FileObjectPageCondition condition) {
        Page<FileObject> page = this.fileObjectService.page(condition);
        List<FileObjectVO> voList = this.fileObjectConverter.toListVO(page.getRecords());
        return Result.build(new PageResult<>(voList, page.getTotal()));
    }

    @ApiOperation("文件对象-分页查询")
    @GetMapping("export")
    public void export(HttpServletResponse response) {
        List<DemoExport> demoExports = new ArrayList<>();
        DemoExport demoExport = new DemoExport();
        demoExport.setSexy("12345");
        demoExport.setName("12");
        demoExports.add(demoExport);
        this.fileExportService.exportExcelData("测试样本", demoExports, response);
    }


}
