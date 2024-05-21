package com.king.file.domain.service;

import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.FileStorageDTO;
import com.king.file.dto.MulFileDownloadDTO;

import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;


/**
 * 文件访问接口
 *
 * @author ZengL
 */
public abstract class IFileHandle {
    /**
     * 给目标路径写入文件，分片上传
     *
     * @param path              路径
     * @param inputStream       流
     * @param sysFileStorageDTO 分片信息
     */
    public abstract void writeSharding(String path, InputStream inputStream, FileStorageDTO sysFileStorageDTO);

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
     * 文件合并
     * 合并+重命名文件 --合成最终状态的文件
     *
     * @param path         路径
     * @param shardingSize 分片大小
     */
    public abstract void merge(String path, int shardingSize);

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
    public abstract Integer initDeskSize();
}
