package com.king.file.domain.service.impl;

import com.king.common.holder.SpringContextHolder;
import com.king.common.utils.RedisUtil;
import com.king.file.domain.entity.FileObject;
import com.king.file.domain.entity.FileSharding;
import com.king.file.domain.service.IFileHandle;
import com.king.file.domain.service.IFileStorageHandle;
import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.MulFileDownloadDTO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.util.List;

import static com.king.common.constants.BizConstant.FILE_LOCAL_STORE_TYPE;
import static com.king.common.constants.BizConstant.FILE_MINIO_STORE_TYPE;
import static com.king.common.constants.RedisConstant.FILE_STORE_TYPE;

/**
 * @author ZengL
 * @description
 * @since 2024/6/7
 */
@Service
public class FileHandleImpl implements IFileHandle {

    public IFileStorageHandle build() {
        String storageKey = RedisUtil.get(FILE_STORE_TYPE);
        if (StringUtils.isNotBlank(storageKey) && FILE_LOCAL_STORE_TYPE.equals(storageKey)) {
            return SpringContextHolder.getBean(FileHandleLocalImpl.class);
        } else if (StringUtils.isNotBlank(storageKey) && FILE_MINIO_STORE_TYPE.equals(storageKey)) {
            return SpringContextHolder.getBean(FileHandleMinioImpl.class);
        } else {
            return SpringContextHolder.getBean(FileHandleLocalImpl.class);
        }
    }

    @Override
    public void write(String path, InputStream inputStream) {
        this.build().write(path, inputStream);
    }

    @Override
    public InputStream getInputStream(String path) {
        return this.build().getInputStream(path);
    }

    @Override
    public void deleteUploading(String path, int shardingSize) {
        this.build().deleteUploading(path, shardingSize);
    }

    @Override
    public void deleteFile(String... paths) {
        this.build().deleteFile(paths);
    }

    @Override
    public void merge(List<FileSharding> fileShardingList) {
        this.build().merge(fileShardingList);
    }

    @Override
    public boolean isTmpFileComplete(String path, long fileSize) {
        return this.build().isTmpFileComplete(path, fileSize);
    }

    @Override
    public void download(FileInfoDTO fileInfoDTO, HttpServletResponse response) {
        this.build().download(fileInfoDTO, response);
    }

    @Override
    public void mulDownload(MulFileDownloadDTO mulFileDownloadDTO, HttpServletResponse response) {
        this.build().mulDownload(mulFileDownloadDTO, response);
    }

    @Override
    public boolean exists(String path) {
        return this.build().exists(path);
    }

    @Override
    public Long deskSize() {
        return this.build().deskSize();
    }

    @Override
    public Integer initDeskSize() {
        return this.build().initDeskSize();
    }

    @Override
    public FileObject getFileObject(String featureMd5) {
        return this.build().getFileObject(featureMd5);
    }

    @Override
    public String getFileStoreName(String featureMd5) {
        return this.build().getFileStoreName(featureMd5);
    }

    @Override
    public String getTmpStoreName(String featureMd5, String shardingFileMd5) {
        return this.build().getTmpStoreName(featureMd5, shardingFileMd5);
    }

}
