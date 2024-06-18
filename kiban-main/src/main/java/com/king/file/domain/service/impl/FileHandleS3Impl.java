package com.king.file.domain.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.DeleteObjectsRequest;
import com.amazonaws.services.s3.model.DeleteObjectsResult;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import com.king.common.config.S3Properties;
import com.king.common.constants.BizConstant;
import com.king.common.constants.RedisConstant;
import com.king.common.exception.KibanException;
import com.king.common.utils.FileSignUtil;
import com.king.common.utils.RedisUtil;
import com.king.file.domain.entity.FileObject;
import com.king.file.domain.entity.FileSharding;
import com.king.file.domain.service.IFileStorageHandle;
import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.MinioServer;
import com.king.file.dto.MulFileDownloadDTO;
import com.king.file.utils.MinioMetricsUtil;
import com.king.file.utils.WonderFileUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriUtils;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.Date;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static com.king.common.constants.BizConstant.ZERO_STRING;
import static com.king.common.constants.ComConstant.ZIP_SUFFIX;
import static com.king.common.constants.DateConstant.DATE_FORMAT_YMDHMS_EMPTY;
import static com.king.common.constants.RedisConstant.FILE_STORE_TYPE;


/**
 * @author ZengL
 */
@Slf4j
@Service
@ConditionalOnClass(S3Properties.class)
public class FileHandleS3Impl extends IFileStorageHandle {

    public static final String OCTET_STREAM = "application/octet-stream";

    @Resource
    private MinioMetricsUtil minioMetricsUtil;
    @Resource
    private S3Properties s3Properties;
    @Resource
    private AmazonS3 amazonS3;

    @Override
    public void write(String path, InputStream inputStream) {
        try {
            path = WonderFileUtil.formatPathLinux(path);
            ObjectMetadata objectMetadata = new ObjectMetadata();
            objectMetadata.setContentLength(inputStream.available());
            objectMetadata.setContentType(OCTET_STREAM);
            byte[] bytes = IOUtils.toByteArray(inputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            // 上传
            this.amazonS3.putObject(this.s3Properties.getBucketName(), path, byteArrayInputStream, objectMetadata);
        } catch (Exception e) {
            log.error("错误[{}]", e.getMessage());
            throw new KibanException("云存储s3 写入文件异常");
        } finally {
            IoUtil.close(inputStream);
        }
    }

    @Override
    public InputStream getInputStream(String path) {
        path = WonderFileUtil.formatPathLinux(path);
        try {
            S3Object object = this.amazonS3.getObject(this.s3Properties.getBucketName(), path);
            return object.getObjectContent();
        } catch (Exception e) {
            throw new KibanException("获取流失败");
        }
    }

    @Override
    public void deleteUploading(String path, int shardingSize) {
        for (int i = 1; i <= shardingSize; i++) {
            this.deleteFile(path + "." + i + BizConstant.FILE_TEMP_SUFFIX);
        }
    }

    @Override
    public void deleteFile(String... paths) {
        DeleteObjectsRequest dor = new DeleteObjectsRequest(this.s3Properties.getBucketName())
                .withKeys(paths);
        DeleteObjectsResult deleteObjectsResult = this.amazonS3.deleteObjects(dor);
        List<DeleteObjectsResult.DeletedObject> deletedObjects = deleteObjectsResult.getDeletedObjects();
        for (DeleteObjectsResult.DeletedObject result : deletedObjects) {
            try {
                result.getKey();
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
            System.out.println("Error in deleting object " + result.getKey() + "; " + result.getVersionId());
        }
    }

    @Override
    public void merge(List<FileSharding> fileShardingList) {
        long start2 = System.currentTimeMillis();
        //合并
        RandomAccessFile randomAccessFile = null;
        String path = this.getFileStoreName(fileShardingList.get(0).getFeatureMd5());
        path = WonderFileUtil.formatPath(path);
        for (FileSharding fileSharding : fileShardingList) {
            InputStream inputStream = this.getInputStream(fileSharding.getFilePath());
            try {
                //创建父路径
                FileUtil.mkParentDirs(path);
                randomAccessFile = new RandomAccessFile(path, "rw");
                //1M缓冲区
                byte[] chars = new byte[1024 * 1024];
                randomAccessFile.seek(fileSharding.getPosition());
                //上传
                int len;
                while ((len = inputStream.read(chars)) != -1) {
                    randomAccessFile.write(chars, 0, len);
                }
            } catch (IOException e) {
                throw new KibanException("本地磁盘 IO写入异常");
            } finally {
                IoUtil.close(inputStream);
                IoUtil.close(randomAccessFile);
            }
        }
        try (InputStream inputStream = new FileInputStream(path)) {
            this.write(path, inputStream);
            this.deleteFile();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        long start3 = System.currentTimeMillis();
        log.info("合并耗时:[{}]", DateUtil.formatBetween(start3 - start2));
    }

    /**
     * 因为是临时文件 还是多个分片 只要上传成功 文件大小就不会缺失
     */
    @Override
    public boolean isTmpFileComplete(String path, long fileSize) {
        return true;
    }

    @Override
    public void download(FileInfoDTO fileInfoDTO, HttpServletResponse response) {
        try {
            String fileName = StringUtils.isBlank(fileInfoDTO.getFileName()) ?
                    FileUtil.getSuffix(fileInfoDTO.getFilePath()) : fileInfoDTO.getFileName();
            // 文件下载
            response.reset();
            response.addHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + UriUtils.encode(fileName, "UTF-8") + "\"");
            InputStream inputStream = this.getInputStream(fileInfoDTO.getFilePath());
            byte[] buffer = new byte[1024 * 1024];
            int byteRead;
            while ((byteRead = inputStream.read(buffer)) != -1) {
                response.getOutputStream().write(buffer, 0, byteRead);
            }
            inputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
            throw new KibanException("无法获取到此文件");
        }
    }

    @Override
    public void mulDownload(MulFileDownloadDTO mulFileDownloadDTO, HttpServletResponse response) {
        String zipFileName = StringUtils.isBlank(mulFileDownloadDTO.getZipFileName()) ?
                DATE_FORMAT_YMDHMS_EMPTY.format(new Date()) : mulFileDownloadDTO.getZipFileName();
        if (!zipFileName.endsWith(ZIP_SUFFIX)) {
            zipFileName += ZIP_SUFFIX;
        }
        // 设置响应的内容类型为下载的文件类型
        response.setContentType("application/zip");
        // 设置响应头，控制浏览器下载文件的默认行为
        response.setHeader("Content-Disposition", "attachment; filename=\"" + UriUtils.encode(zipFileName, "UTF-8") + "\"");
        // 创建ZIP输出流
        try (ZipOutputStream zipOutputStream = new ZipOutputStream(response.getOutputStream())) {
            for (FileInfoDTO download : mulFileDownloadDTO.getFileDownload()) {
                // 读取文件内容
                try (InputStream inputStream = this.getInputStream(download.getFilePath())) {
                    // 添加ZIP条目
                    String fileName = download.getFileName();
                    zipOutputStream.putNextEntry(new ZipEntry(fileName));
                    // 写入文件内容到ZIP输出流
                    IOUtils.copy(inputStream, zipOutputStream);
                    zipOutputStream.closeEntry();
                }
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }

    @Override
    public boolean exists(String path) {
        boolean exists = false;
        try {
            exists = this.amazonS3.doesObjectExist(this.s3Properties.getBucketName(), path);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return exists;
    }

    @Override
    public Long deskSize() {
        String desk = RedisUtil.get(RedisConstant.FILE_DESK_CAPACITY);
        if (StringUtils.isNotBlank(desk)) {
            return Long.parseLong(desk);
        }
        return 0L;
    }

    @Override
    public Integer initDeskSize() {
        Long totalSpace;
        int totalGb;
        try {
            String desk = RedisUtil.get(RedisConstant.FILE_DESK_CAPACITY);
            if (null != desk && !ZERO_STRING.equals(desk)) {
                totalSpace = Long.parseLong(desk);
            } else {
                log.info("######开始获取minio文件存储最大容量");
                List<MinioServer> serverList = this.minioMetricsUtil.getMinioServers();
                if (CollectionUtils.isEmpty(serverList)) {
                    return 0;
                }
                totalSpace = serverList.stream().mapToLong(server -> server.getDrives().get(0).getTotalSpace()).sum();
                RedisUtil.set(RedisConstant.FILE_DESK_CAPACITY, String.valueOf(totalSpace));
            }
            // 考虑到Minio的存储效率可能会达到50%，所以这里除以2
            long gbLong = (totalSpace / 1024 / 1024 / 1024) / 2;
            totalGb = Integer.parseInt(Long.toString(gbLong));
            return totalGb;
        } catch (Exception e) {
            log.error("获取磁盘总容量大小失败：", e);
            return 0;
        }
    }

    @Override
    public FileObject getFileObject(String featureMd5) {
        FileObject fileObject = new FileObject();
        String fileStoreName = this.getFileStoreName(featureMd5);
        try {
            InputStream inputStream = this.getInputStream(fileStoreName);
            String fileSign = FileSignUtil.getFileSign(inputStream);
            String name = FilenameUtils.getName(fileStoreName);
            fileObject.setFileMd5(fileSign);
            fileObject.setFeatureMd5(featureMd5);
            fileObject.setFilePath(fileStoreName);
            fileObject.setFileName(name);
            fileObject.setSize((long) inputStream.available());
            fileObject.setStorageType(Integer.parseInt(RedisUtil.get(FILE_STORE_TYPE)));
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return fileObject;
    }

}
