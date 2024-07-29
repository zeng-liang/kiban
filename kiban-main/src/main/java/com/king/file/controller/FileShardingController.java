package com.king.file.controller;

import com.king.common.response.Result;
import com.king.file.domain.service.IFileShardingService;
import com.king.file.vo.ShardingInitFileVO;
import com.king.file.vo.ShardingMergeVO;
import com.king.file.vo.ShardingUploadVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * 文件分片前端控制器
 *
 * @author ZengL
 * @description 文件分片前端控制器
 * @since 2024-05-28
 */
@RestController
@Api(tags = "文件分片页面")
@RequestMapping("/file-sharding")
public class FileShardingController {

    @Resource
    private IFileShardingService fileShardingService;

    @ApiOperation("文件对象-分片上传、断点续传、秒传")
    @PostMapping("init-file")
    public Result<ShardingInitFileVO> initFile(int totalSharding, String featureMd5) {
        ShardingInitFileVO shardingUploadVO = this.fileShardingService.initFile(totalSharding, featureMd5);
        return Result.build(shardingUploadVO);
    }

    @ApiOperation("文件对象-分片上传、断点续传、秒传")
    @PostMapping("sharding-upload")
    public Result<ShardingUploadVO> shardingUpload(int index, int totalSharding, String fileMd5, String featureMd5, MultipartFile file) {
        ShardingUploadVO shardingUploadVO = this.fileShardingService.shardingUpload(index, totalSharding, fileMd5, featureMd5, file);
        return Result.build(shardingUploadVO);
    }

    @ApiOperation("文件对象-分片合并")
    @PostMapping("sharding-merge")
    public Result<ShardingMergeVO> shardingMerge(String featureMd5) {
        ShardingMergeVO shardingUploadVO = this.fileShardingService.shardingMerge(featureMd5);
        return Result.build(shardingUploadVO);
    }

    @ApiOperation("文件对象-分片删除")
    @PostMapping("sharding-delete")
    public Result<Void> shardingDelete(String featureMd5) {
        this.fileShardingService.shardingDelete(featureMd5);
        return Result.success();
    }
}
