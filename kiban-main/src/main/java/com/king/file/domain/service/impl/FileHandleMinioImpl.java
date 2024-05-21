package com.king.file.domain.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import com.king.common.constants.BizConstant;
import com.king.common.constants.RedisConstant;
import com.king.common.exception.KibanException;
import com.king.common.utils.RedisUtil;
import com.king.file.domain.service.IFileHandle;
import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.FileStorageDTO;
import com.king.file.dto.MinioServer;
import com.king.file.dto.MulFileDownloadDTO;
import com.king.file.utils.MinioMetricsUtil;
import com.king.file.utils.WonderFileUtil;
import io.minio.*;
import io.minio.messages.DeleteError;
import io.minio.messages.DeleteObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.AutoCloseInputStream;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.util.UriUtils;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static com.king.common.constants.BizConstant.ZERO_STRING;
import static com.king.common.constants.ComConstant.ZIP_SUFFIX;
import static com.king.common.constants.DateConstant.DATE_FORMAT_YMDHMS_EMPTY;


/**
 * @author ZengL
 */
@Service("fileHandleService")
@ConditionalOnProperty(prefix = "fileStorage", name = "switch", havingValue = "minIO")
@Slf4j
public class FileHandleMinioImpl extends IFileHandle {
    @Resource
    private MinioClient minioClient;
    @Resource
    private MinioMetricsUtil minioMetricsUtil;
    @Value("${fileStorage.minio.bucketName}")
    private String bucketName;

    public FileHandleMinioImpl() {
        log.error("minio启动");
    }

    @Override
    public void writeSharding(String path, InputStream inputStream, FileStorageDTO sysFileStorageDTO) {
        try {
            path = WonderFileUtil.formatPathLinux(path);
            long start1 = System.currentTimeMillis();
            //上传
            this.minioClient.putObject(PutObjectArgs.builder()
                    .bucket(this.bucketName)
                    .object(path + "." + sysFileStorageDTO.getIndex() + BizConstant.FILE_TEMP_SUFFIX)
                    //partSize若为-1,则让minio自行决定包的大小
                    .stream(inputStream, sysFileStorageDTO.getChunkSize(), -1)
                    .contentType(sysFileStorageDTO.getContentType())
                    .build()
            );//临时文件


            long start2 = System.currentTimeMillis();
            log.info("上传[{}]耗时:[{}]", sysFileStorageDTO.getIndex(), DateUtil.formatBetween(start2 - start1));
        } catch (Exception e) {

            log.error("错误[{}]", e.getMessage(), e);
            throw new KibanException("minio 写入文件异常");
        } finally {
            IoUtil.close(inputStream);
        }
    }


    @Override
    public void write(String path, InputStream inputStream) {
        try {
            path = WonderFileUtil.formatPathLinux(path);
            int objectSize = inputStream.available();
            //上传
            this.minioClient.putObject(PutObjectArgs.builder()
                    .bucket(this.bucketName)
                    .object(path)
                    .contentType("application/octet-stream")
                    .stream(new AutoCloseInputStream(inputStream), objectSize, -1)
                    .build()
            );
        } catch (Exception e) {
            log.error("错误[{}]", e.getMessage());
            throw new KibanException("minio 写入文件异常");
        } finally {
            IoUtil.close(inputStream);
        }
    }

    @Override
    public InputStream getInputStream(String path) {
        path = WonderFileUtil.formatPathLinux(path);
        path = this.getPath(path);
        try {
            GetObjectArgs.Builder builder = GetObjectArgs.builder().bucket(this.bucketName).object(path);
            return this.minioClient.getObject(builder.build());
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
        List<String> objects = Arrays.asList(paths);
        List<DeleteObject> dos = objects.stream().map(DeleteObject::new).collect(Collectors.toList());
        Iterable<Result<DeleteError>> results = this.minioClient.removeObjects(RemoveObjectsArgs.builder().bucket(this.bucketName).objects(dos).build());
        for (Result<DeleteError> result : results) {
            DeleteError error = null;
            try {
                error = result.get();
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
            System.out.println("Error in deleting object " + error.objectName() + "; " + error.message());
        }
    }

    @Override
    public void merge(String path, int shardingSize) {
        try {
            //1.合并
            path = WonderFileUtil.formatPathLinux(path);

            long start2 = System.currentTimeMillis();
            List<ComposeSource> sources = new ArrayList<>();
            List<DeleteObject> removeObj = new ArrayList<>();
            log.info("开始合并");
            for (int i = 1; i <= shardingSize; i++) {
                ComposeSource source = ComposeSource.builder()
                        .bucket(this.bucketName)
                        .object(path + "." + i + BizConstant.FILE_TEMP_SUFFIX)
                        .build();
                sources.add(source);
                removeObj.add(new DeleteObject(path + "." + i + BizConstant.FILE_TEMP_SUFFIX));
            }
            //合并
            ComposeObjectArgs composeObjectArgs = ComposeObjectArgs.builder()
                    .bucket(this.bucketName)
                    .object(path)
                    .sources(sources)
                    .build();
            this.minioClient.composeObject(composeObjectArgs);
            long start3 = System.currentTimeMillis();
            log.info("合并耗时:[{}]", DateUtil.formatBetween(start3 - start2));
            //2.删除 分片
            Iterable<Result<DeleteError>> results = this.minioClient.removeObjects(RemoveObjectsArgs.builder().bucket(this.bucketName).objects(removeObj).build());
            for (Result<DeleteError> result : results) {
                DeleteError deleteError = result.get();
                if (deleteError != null) {
                    log.info("删除耗时:[{}],[{}]", deleteError.objectName(), deleteError.message());
                }
            }
            long start4 = System.currentTimeMillis();
            log.info("删除耗时:[{}]", DateUtil.formatBetween(start4 - start3));
        } catch (Exception e) {
            log.error("minio合并异常:[{}]", e.getMessage());
            throw new KibanException("minio 合并异常");
        }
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

            GetObjectArgs.Builder builder = GetObjectArgs.builder().bucket(this.bucketName).object(fileInfoDTO.getFilePath());
            InputStream inputStream = this.minioClient.getObject(builder.build());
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
                try (InputStream inputStream = this.minioClient.getObject(GetObjectArgs.builder().bucket(this.bucketName).object(download.getFilePath()).build())) {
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
            this.minioClient.statObject(StatObjectArgs.builder().bucket(this.bucketName).object(path).build());
            exists = true;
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

    private String getPath(String path) {
        boolean exists = false;
        try {
            this.minioClient.statObject(StatObjectArgs.builder().bucket(this.bucketName).object(path).build());
            exists = true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        if (!exists) {
            try {
                String temp = path.replaceAll(RedisUtil.get(RedisConstant.FILE_UPLOAD_DIR), "");
                this.minioClient.statObject(StatObjectArgs.builder().bucket(this.bucketName).object(temp).build());
                path = temp;
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
        return path;
    }

}
