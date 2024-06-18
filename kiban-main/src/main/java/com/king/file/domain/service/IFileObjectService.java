package com.king.file.domain.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.king.file.domain.entity.FileObject;
import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.MulFileDownloadDTO;
import com.king.file.dto.page.FileObjectPageCondition;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 文件对象服务类
 *
 * @author ZengL
 * @description 文件对象服务类
 * @since 2024-05-08
 */
public interface IFileObjectService extends IService<FileObject> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<FileObject> page(FileObjectPageCondition condition);

    /**
     * 文件上传
     *
     * @param featureMd5 特征md5
     * @param file       文件列表
     * @return 上传结果
     */
    FileObject upload(String featureMd5, MultipartFile file);

    /**
     * 根据特征md5获取数据
     *
     * @param featureMd5 特征md5
     * @return 数据
     */
    FileObject getByFeatureMd5(String featureMd5);

    /**
     * 根据md5获取数据
     *
     * @param fileMd5 特征md5
     * @return 数据
     */
    FileObject getByFileMd5(String fileMd5);

    /**
     * 文件下载校验
     *
     * @param id id
     * @return 是否存在
     */
    boolean downloadCheck(Long id);

    /**
     * 文件下载
     *
     * @param fileInfoDTO 下载参数
     * @param response    输出流
     */
    void download(FileInfoDTO fileInfoDTO, HttpServletResponse response);

    /**
     * 多文件下载校验
     *
     * @param ids ids
     * @return 是否存在
     */
    boolean mulDownloadCheck(List<Long> ids);

    /**
     * 多文件下载
     *
     * @param mulFileDownloadDTO 文件参数
     * @param response           输出流
     */
    void mulDownload(MulFileDownloadDTO mulFileDownloadDTO, HttpServletResponse response);

    /**
     * 文件删除
     *
     * @param deleteInfo 删除信息
     */
    void delete(List<FileInfoDTO> deleteInfo);

    /**
     * 文件MD5和特征MD5 进行文件保存
     *
     * @param fileSign      文件MD5
     * @param featureMd5    特征MD5
     * @param fileStoreName 文件存储路径
     * @param length        文件大小
     */
    void saveByMd5(String fileSign, String featureMd5, String fileStoreName, long length);

    /**
     * 获取磁盘大小
     *
     * @return 磁盘大小
     */
    Integer initDeskSize();
}
