package com.king.file.domain.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import com.king.common.constants.BizConstant;
import com.king.common.constants.RedisConstant;
import com.king.common.exception.KibanException;
import com.king.common.utils.RedisUtil;
import com.king.file.domain.entity.FileSharding;
import com.king.file.domain.service.IFileStorageHandle;
import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.MulFileDownloadDTO;
import com.king.file.utils.WonderFileUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static com.king.common.constants.ComConstant.ZIP_SUFFIX;
import static com.king.common.constants.DateConstant.DATE_FORMAT_YMDHMS_EMPTY;


/**
 * @author ZengL
 */
@Slf4j
@Service
public class FileHandleLocalImpl extends IFileStorageHandle {

    @Override
    public void write(String path, InputStream inputStream) {
        path = WonderFileUtil.formatPath(path);
        FileUtil.mkParentDirs(path);
        File fileTmp = new File(path);
        try {
            Files.copy(inputStream, fileTmp.toPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public InputStream getInputStream(String path) {
        path = WonderFileUtil.formatPath(path);
        try {
            return Files.newInputStream(Paths.get(path));
        } catch (IOException e) {
            throw new KibanException(e);
        }
    }

    @Override
    public void deleteFile(String... paths) {
        for (String path : paths) {
            path = WonderFileUtil.formatPath(path);
            FileUtil.del(path);
        }
    }

    @Override
    public void deleteUploading(String path, int shardingSize) {
        this.deleteFile(path + BizConstant.FILE_TEMP_SUFFIX);
    }

    @Override
    public void merge(List<FileSharding> fileShardingList) {
        //合并
        RandomAccessFile randomAccessFile = null;
        String featureMd5 = fileShardingList.get(0).getFeatureMd5();
        String path = this.getFileStoreName(featureMd5);
        path = WonderFileUtil.formatPath(path);
        FileInputStream inputStream = null;
        for (FileSharding fileSharding : fileShardingList) {
            File fileTmp = new File(fileSharding.getFilePath());
            try {
                //创建父路径
                FileUtil.mkParentDirs(path);
                randomAccessFile = new RandomAccessFile(path, "rw");
                //1M缓冲区
                byte[] chars = new byte[1024 * 1024];
                randomAccessFile.seek(fileSharding.getPosition());
                //上传
                int len;
                inputStream = new FileInputStream(fileTmp);
                while ((len = inputStream.read(chars)) != -1) {
                    randomAccessFile.write(chars, 0, len);
                }
            } catch (IOException e) {
                this.deleteFile(path);
                throw new KibanException("本地磁盘 IO写入异常");
            } finally {
                IoUtil.close(inputStream);
                IoUtil.close(randomAccessFile);
            }
        }
        if (this.checkFileMd5(featureMd5, path)) {
            this.deleteFile(path);
        }
    }

    @Override
    public boolean isTmpFileComplete(String path, long fileSize) {
        boolean b = this.exists(path + BizConstant.FILE_TEMP_SUFFIX);
        log.info("文件校验完整性校验:[{}],[{}]", b, new File(path + BizConstant.FILE_TEMP_SUFFIX).length());
        return b && new File(path + BizConstant.FILE_TEMP_SUFFIX).length() == fileSize;
    }

    @Override
    public void download(FileInfoDTO fileInfoDTO, HttpServletResponse response) {
        try {
            String fileName = StringUtils.isBlank(fileInfoDTO.getFileName()) ?
                    FileUtil.getSuffix(fileInfoDTO.getFilePath()) : fileInfoDTO.getFileName();
            File file = new File(fileInfoDTO.getFilePath());
            // 文件下载
            response.reset();
            response.addHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment;fileName=\"" + UriUtils.encode(fileName, "UTF-8") + "\"");

            InputStream inputStream = new FileInputStream(file);

            byte[] buffer = new byte[1024 * 1024];
            int byteRead;
            while ((byteRead = inputStream.read(buffer)) != -1) {
                response.getOutputStream().write(buffer, 0, byteRead);
            }
            inputStream.close();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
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
                try (InputStream inputStream = new FileInputStream(download.getFilePath())) {
                    // 添加ZIP条目
                    String fileName = download.getFileName();
                    zipOutputStream.putNextEntry(new ZipEntry(fileName));
                    // 写入文件内容到ZIP输出流
                    IOUtils.copy(inputStream, zipOutputStream);
                    zipOutputStream.closeEntry();
                }
            }
        } catch (IOException ioException) {
            log.error(ioException.getMessage(), ioException);
        }
    }

    @Override
    public boolean exists(String path) {
        path = WonderFileUtil.formatPath(path);
        File file1 = new File(path);
        return file1.exists() && file1.isFile();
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
    public Long initDeskSize() {
        try {
            Long totalSpace;
            String desk = RedisUtil.get(RedisConstant.FILE_DESK_CAPACITY);
            if (null != desk) {
                totalSpace = Long.parseLong(desk);
            } else {
                File uploadFile = new File(RedisUtil.get(RedisConstant.FILE_UPLOAD_DIR));
                if (!uploadFile.exists()) {
                    uploadFile = new File("/");
                }
                totalSpace = uploadFile.getTotalSpace();
                RedisUtil.set(RedisConstant.FILE_DESK_CAPACITY, String.valueOf(totalSpace));
            }
            return totalSpace;
        } catch (Exception e) {
            log.error("获取磁盘总容量大小失败：", e);
            return 0L;
        }
    }

}
