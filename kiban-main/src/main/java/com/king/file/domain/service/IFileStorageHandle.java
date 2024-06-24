package com.king.file.domain.service;

import com.king.common.utils.FileSignUtil;
import com.king.common.utils.RedisUtil;
import com.king.file.domain.entity.FileObject;
import com.king.file.domain.entity.FileSharding;
import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.MulFileDownloadDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.InputStream;
import java.util.List;

import static com.king.common.constants.ComConstant.SLASH;
import static com.king.common.constants.ComConstant.TMP_SUFFIX;
import static com.king.common.constants.RedisConstant.*;


/**
 * 文件访问接口
 *
 * @author ZengL
 */
@Slf4j
public abstract class IFileStorageHandle {

    /**
     * 写入文件
     *
     * @param path        路径
     * @param inputStream 流
     */
    public abstract void write(String path, InputStream inputStream);

    /**
     * 获取文件流
     *
     * @param path 路径
     * @return 文件流
     */
    public abstract InputStream getInputStream(String path);

    /**
     * 删除分片
     *
     * @param path         路径
     * @param shardingSize 分片大小
     */
    public abstract void deleteUploading(String path, int shardingSize);

    /**
     * 文件删除
     * 无论是服务器还是本地磁盘都会进行删除
     *
     * @param paths 路径
     */
    public abstract void deleteFile(String... paths);

    /**
     * 分片文件合并
     *
     * @param fileShardingList 分片信息
     */
    public abstract void merge(List<FileSharding> fileShardingList);

    /**
     * 文件完整性校验,判断文件的大小是否一致
     *
     * @param path     文件路径
     * @param fileSize 文件大小
     * @return 是否完整
     */
    public abstract boolean isTmpFileComplete(String path, long fileSize);

    /**
     * 文件下载
     *
     * @param fileInfoDTO 下载参数
     * @param response    输出流
     */
    public abstract void download(FileInfoDTO fileInfoDTO, HttpServletResponse response);

    /**
     * 文件批量下载
     *
     * @param mulFileDownloadDTO 原路径和文件名
     * @param response           输出流
     */
    public abstract void mulDownload(MulFileDownloadDTO mulFileDownloadDTO, HttpServletResponse response);

    /**
     * 此文件在文件系统中是否存在
     *
     * @param path 路径
     * @return 是否存在
     */
    public abstract boolean exists(String path);

    /**
     * 获取存储空间
     *
     * @return 空间大小b
     */
    public abstract Long deskSize();

    /**
     * 初始化大小
     *
     * @return 空间大小b
     */
    public abstract Long initDeskSize();

    /**
     * 获取文件签名 md5 sha3
     *
     * @param featureMd5 特征md5
     * @return FileObject 文件对象
     */
    public FileObject getFileObject(String featureMd5) {
        FileObject fileObject = new FileObject();
        String fileStoreName = this.getFileStoreName(featureMd5);
        File file = new File(fileStoreName);
        String fileSign = FileSignUtil.getFileSign(fileStoreName);
        String name = FilenameUtils.getName(fileStoreName);
        fileObject.setFileMd5(fileSign);
        fileObject.setFeatureMd5(featureMd5);
        fileObject.setFilePath(fileStoreName);
        fileObject.setFileName(name);
        fileObject.setSize(file.length());
        fileObject.setStorageType(Integer.parseInt(RedisUtil.get(FILE_STORE_TYPE)));
        return fileObject;
    }

    /**
     * 获取文件存储路径
     *
     * @param featureMd5 特征md5
     * @return 文件存储路径
     */
    public String getFileStoreName(String featureMd5) {
        return RedisUtil.get(FILE_UPLOAD_DIR) + SLASH + featureMd5.substring(0, 2) + SLASH + featureMd5;
    }

    /**
     * 获取分片文件存储路径
     *
     * @param shardingFileMd5 分片文件的MD5
     * @return 分片文件存储路径
     */
    public String getTmpStoreName(String featureMd5, String shardingFileMd5) {
        return RedisUtil.get(FILE_TEMP_DIR) + SLASH + featureMd5 + SLASH + shardingFileMd5 + TMP_SUFFIX;
    }

    /**
     * 计算文件的特征MD5
     *
     * @param featureMd5 传递的特征MD5
     * @param path       文件
     */
    public boolean checkFileMd5(String featureMd5, String path) {
        try {
            String fileSign = FileSignUtil.getMD5OfFilePart(new File(path));
            return StringUtils.isBlank(fileSign) || !fileSign.equals(featureMd5);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return true;
        }
    }
}
