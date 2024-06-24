package com.king.file.domain.service.impl;

import cn.hutool.core.io.unit.DataSizeUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.exception.KibanException;
import com.king.common.utils.FileSignUtil;
import com.king.common.utils.RedisUtil;
import com.king.file.domain.entity.FileObject;
import com.king.file.domain.entity.FileSharding;
import com.king.file.domain.mapper.FileShardingMapper;
import com.king.file.domain.service.IFileHandle;
import com.king.file.domain.service.IFileObjectService;
import com.king.file.domain.service.IFileShardingService;
import com.king.file.vo.ShardingMergeVO;
import com.king.file.vo.ShardingUploadVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import static com.king.common.constants.RedisConstant.FILE_STORE_TYPE;

/**
 * 文件分片服务实现类
 *
 * @author ZengL
 * @description 文件分片服务实现类
 * @since 2024-05-28
 */
@Service
public class FileShardingServiceImpl extends ServiceImpl<FileShardingMapper, FileSharding> implements IFileShardingService {

    /**
     * 10MB一个分片
     */
    private final static long SHARDING_SIZE = Long.parseLong(Long.toString(DataSizeUtil.parse("100MB")));

    @Resource
    private IFileObjectService fileObjectService;
    @Resource
    private IFileHandle fileHandle;

    @Override
    public ShardingUploadVO shardingUpload(int chunk, int chunks, String fileMd5, String featureMd5, MultipartFile file) {
        //文件秒传判断
        ShardingUploadVO shardingUploadVO = new ShardingUploadVO();
        FileObject byFeatureMd5 = this.fileObjectService.getByFeatureMd5(featureMd5);
        if (ObjectUtil.isNotNull(byFeatureMd5)) {
            shardingUploadVO.setUploadResult(true);
            shardingUploadVO.setUploadMessage(1);
            return shardingUploadVO;
        }
        //文件断点续传判断
        long start = (chunk * SHARDING_SIZE);
        String tmpStoreName = this.fileHandle.getTmpStoreName(featureMd5, fileMd5);
        long fileSize = file.getSize();

        FileSharding fileSharding = new FileSharding(chunk, chunks, start, fileMd5, featureMd5, tmpStoreName, fileSize, Integer.parseInt(RedisUtil.get(FILE_STORE_TYPE)));
        FileSharding byParam = this.getByParam(fileSharding);
        if (ObjectUtil.isNotEmpty(byParam)) {
            shardingUploadVO.setUploadResult(true);
            shardingUploadVO.setUploadMessage(2);
            return shardingUploadVO;
        }
        this.checkChunkFileMd5(fileMd5, file);
        //分片上传
        try {
            this.fileHandle.write(tmpStoreName, file.getInputStream());
            this.save(fileSharding);
            List<FileSharding> fileShardingList = this.getByFeatureMd5(featureMd5);
            shardingUploadVO.setUploadResult(true);
            if (ObjectUtil.isNotEmpty(fileShardingList) && fileShardingList.size() == chunks) {
                shardingUploadVO.setUploadMessage(4);
            } else {
                shardingUploadVO.setUploadMessage(3);
            }
            return shardingUploadVO;
        } catch (IOException ioException) {
            this.log.error(ioException.getMessage(), ioException);
            shardingUploadVO.setUploadResult(false);
            return shardingUploadVO;
        }
    }

    /**
     * 校验分片文件的MD是否一致
     *
     * @param fileMd5 上传的MD5
     * @param file    文件
     */
    private void checkChunkFileMd5(String fileMd5, MultipartFile file) {
        String fileSign = FileSignUtil.getChunkMd5(file);
        if (StringUtils.isBlank(fileSign) || !fileSign.equals(fileMd5)) {
            throw new KibanException("MD5校验失败，请重新上传");
        }
    }

    @Override
    public ShardingMergeVO shardingMerge(String featureMd5) {
        ShardingMergeVO shardingMergeVO = new ShardingMergeVO();
        try {
            List<FileSharding> fileShardingList = this.getByFeatureMd5(featureMd5);
            this.fileHandle.merge(fileShardingList);
            FileObject fileObject = this.fileHandle.getFileObject(featureMd5);
            this.fileObjectService.save(fileObject);
            shardingMergeVO.setMergeResult(true);
            shardingMergeVO.setFeatureMd5(featureMd5);
            shardingMergeVO.setUploadProcess(100);
            //异步文件数据删除
            CompletableFuture.runAsync(() -> this.fileDelete(fileShardingList));
            return shardingMergeVO;
        } catch (Exception e) {
            this.log.error(e.getMessage(), e);
            shardingMergeVO.setMergeResult(false);
            shardingMergeVO.setFeatureMd5(featureMd5);
            return shardingMergeVO;
        }

    }

    private void fileDelete(List<FileSharding> fileShardingList) {
        List<Long> pathIds = fileShardingList.stream().map(FileSharding::getId).collect(Collectors.toList());
        this.fileHandle.deleteFile(fileShardingList.stream().map(FileSharding::getFilePath).toArray(String[]::new));
        this.removeByIds(pathIds);
    }

    @Override
    public void shardingDelete(String featureMd5) {
        List<FileSharding> fileShardingList = this.getByFeatureMd5(featureMd5);
        List<Long> pathIds = fileShardingList.stream().map(FileSharding::getId).collect(Collectors.toList());
        this.fileHandle.deleteFile(fileShardingList.stream().map(FileSharding::getFilePath).toArray(String[]::new));
        this.removeByIds(pathIds);
    }


    public List<FileSharding> getByFeatureMd5(String featureMd5) {
        LambdaQueryWrapper<FileSharding> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FileSharding::getFeatureMd5, featureMd5);
        queryWrapper.orderByAsc(FileSharding::getChunk);
        return this.list(queryWrapper);
    }

    public FileSharding getByParam(FileSharding fileSharding) {
        LambdaQueryWrapper<FileSharding> queryWrapper = new LambdaQueryWrapper<>();
        if (ObjectUtil.isNotEmpty(fileSharding.getChunk())) {
            queryWrapper.eq(FileSharding::getChunk, fileSharding.getChunk());
        }
        if (ObjectUtil.isNotEmpty(fileSharding.getChunks())) {
            queryWrapper.eq(FileSharding::getChunks, fileSharding.getChunks());
        }
        if (ObjectUtil.isNotEmpty(fileSharding.getPosition())) {
            queryWrapper.eq(FileSharding::getPosition, fileSharding.getPosition());
        }
        if (StringUtils.isNotBlank(fileSharding.getFileMd5())) {
            queryWrapper.eq(FileSharding::getFileMd5, fileSharding.getFileMd5());
        }
        if (StringUtils.isNotBlank(fileSharding.getFeatureMd5())) {
            queryWrapper.eq(FileSharding::getFeatureMd5, fileSharding.getFeatureMd5());
        }
        if (StringUtils.isNotBlank(fileSharding.getFilePath())) {
            queryWrapper.eq(FileSharding::getFilePath, fileSharding.getFilePath());
        }
        if (ObjectUtil.isNotEmpty(fileSharding.getSize())) {
            queryWrapper.eq(FileSharding::getSize, fileSharding.getSize());
        }
        if (ObjectUtil.isNotEmpty(fileSharding.getStorageType())) {
            queryWrapper.eq(FileSharding::getStorageType, fileSharding.getStorageType());
        }
        queryWrapper.last("limit 1");
        return this.getOne(queryWrapper);
    }


}
