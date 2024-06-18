package com.king.file.domain.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.king.common.constants.enums.DataStatusEnum;
import com.king.common.constants.enums.SortEnum;
import com.king.common.response.PageUtilPlus;
import com.king.common.utils.FileSignUtil;
import com.king.common.utils.RedisUtil;
import com.king.file.domain.entity.FileObject;
import com.king.file.domain.mapper.FileObjectMapper;
import com.king.file.domain.service.IFileHandle;
import com.king.file.domain.service.IFileObjectService;
import com.king.file.dto.FileInfoDTO;
import com.king.file.dto.MulFileDownloadDTO;
import com.king.file.dto.page.FileObjectPageCondition;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

import static com.king.common.constants.RedisConstant.FILE_STORE_TYPE;

/**
 * 文件对象服务实现类
 *
 * @author ZengL
 * @description 文件对象服务实现类
 * @since 2024-05-08
 */
@Service
public class FileObjectServiceImpl extends ServiceImpl<FileObjectMapper, FileObject> implements IFileObjectService {

    @Resource
    private IFileHandle fileHandle;

    @Override
    public Page<FileObject> page(FileObjectPageCondition condition) {
        Page<FileObject> page = new Page<>(condition.getPageNum(), condition.getPageSize());
        LambdaQueryWrapper<FileObject> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(condition.getFileName())) {
            queryWrapper.like(FileObject::getFileName, condition.getFileName());
        }
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), FileObject.class);
        queryWrapper.eq(FileObject::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public FileObject upload(String featureMd5, MultipartFile file) {
        try {
            FileObject byFeatureMd5 = this.getByFeatureMd5(featureMd5);
            if (ObjectUtil.isNotNull(byFeatureMd5)) {
                return byFeatureMd5;
            }
            String fileStorePath = this.fileHandle.getFileStoreName(featureMd5);
            this.fileHandle.write(fileStorePath, file.getInputStream());
            return this.createFileObject(fileStorePath, file, featureMd5);
        } catch (Exception e) {
            this.log.error(e.getMessage(), e);
        }
        return null;
    }

    private FileObject createFileObject(String fileStoreName, MultipartFile file, String featureMd5) {
        FileObject model = new FileObject();
        model.setFileMd5(FileSignUtil.getFileSign(file));
        model.setFileName(featureMd5);
        model.setFilePath(fileStoreName);
        model.setSize(file.getSize());
        model.setFeatureMd5(featureMd5);
        model.setStorageType(Integer.parseInt(RedisUtil.get(FILE_STORE_TYPE)));
        this.save(model);
        return model;
    }


    @Override
    public FileObject getByFeatureMd5(String featureMd5) {
        LambdaQueryWrapper<FileObject> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FileObject::getFeatureMd5, featureMd5);
        queryWrapper.eq(FileObject::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        queryWrapper.last("limit 1");
        return this.getOne(queryWrapper);
    }

    @Override
    public FileObject getByFileMd5(String fileMd5) {
        LambdaQueryWrapper<FileObject> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(FileObject::getFileMd5, fileMd5);
        queryWrapper.eq(FileObject::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        queryWrapper.last("limit 1");
        return this.getOne(queryWrapper);
    }

    @Override
    public boolean downloadCheck(Long id) {
        FileObject byId = this.getById(id);
        return this.fileHandle.exists(byId.getFilePath());
    }

    @Override
    public void download(FileInfoDTO fileInfoDTO, HttpServletResponse response) {
        this.fileHandle.download(fileInfoDTO, response);
    }

    @Override
    public boolean mulDownloadCheck(List<Long> ids) {
        for (Long id : ids) {
            FileObject byId = this.getById(id);
            if (!this.fileHandle.exists(byId.getFilePath())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void mulDownload(MulFileDownloadDTO mulFileDownloadDTO, HttpServletResponse response) {
        this.fileHandle.mulDownload(mulFileDownloadDTO, response);
    }

    @Override
    public void delete(List<FileInfoDTO> deleteInfo) {
        this.fileHandle.deleteFile(deleteInfo.stream().map(FileInfoDTO::getFilePath).toArray(String[]::new));
        List<Long> ids = deleteInfo.stream().map(FileInfoDTO::getId).collect(Collectors.toList());
        this.removeByIds(ids);
    }

    @Override
    public void saveByMd5(String fileSign, String featureMd5, String fileStoreName, long length) {
        FileObject fileObject = new FileObject();
        String name = FilenameUtils.getName(fileStoreName);
        fileObject.setFileMd5(fileSign);
        fileObject.setFeatureMd5(featureMd5);
        fileObject.setFilePath(fileStoreName);
        fileObject.setFileName(name);
        fileObject.setSize(length);
        fileObject.setStorageType(Integer.parseInt(RedisUtil.get(FILE_STORE_TYPE)));
        this.save(fileObject);
    }

    @Override
    public Integer initDeskSize() {
        return this.fileHandle.initDeskSize();
    }

}
