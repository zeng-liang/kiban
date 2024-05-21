package com.king.file.domain.service.impl;

import cn.hutool.core.io.FileUtil;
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
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;

import static com.king.common.constants.ComConstant.COMMA;
import static com.king.common.constants.ComConstant.SLASH;
import static com.king.common.constants.RedisConstant.FILE_STORAGE_TYPE;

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
        PageUtilPlus.setOrderOne(queryWrapper, condition.getField(), SortEnum.DESC.getValue().equalsIgnoreCase(condition.getOrder()), FileObject.class);
        queryWrapper.eq(FileObject::getDelFlag, DataStatusEnum.NO_DELETE_FLAG.getValue());
        return this.baseMapper.selectPage(page, queryWrapper);
    }

    @Override
    public FileObject upload(MultipartFile file, String featureMd5) {
        try {
            FileObject byFeatureMd5 = this.getByFeatureMd5(featureMd5);
            if (ObjectUtil.isNotNull(byFeatureMd5)) {
                return byFeatureMd5;
            }
            String fileStoreName = this.getFileStoreName(featureMd5, file.getOriginalFilename());
            this.fileHandle.write(fileStoreName, file.getInputStream());
            return this.createFileObject(fileStoreName, file, featureMd5);
        } catch (Exception e) {
            this.log.error(e.getMessage(), e);
        }
        return null;
    }

    private FileObject createFileObject(String fileStoreName, MultipartFile file, String featureMd5) {
        FileObject model = new FileObject();
        model.setFileMd5(FileSignUtil.getFileSign(file));
        model.setFileName(featureMd5 + COMMA + FileUtil.getSuffix(file.getOriginalFilename()));
        model.setFilePath(fileStoreName);
        model.setSize(file.getSize());
        model.setFeatureMd5(featureMd5);
        model.setStorageType(Integer.parseInt(RedisUtil.get(FILE_STORAGE_TYPE)));
        this.save(model);
        return model;
    }

    /**
     * 获取文件存储路径
     *
     * @param featureMd5 特征md5
     * @param fileName   文件名称
     * @return 文件存储路径
     */
    private String getFileStoreName(String featureMd5, String fileName) {
        return SLASH + featureMd5.substring(0, 2) + SLASH + featureMd5 + COMMA + FileUtil.getSuffix(fileName);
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
}
