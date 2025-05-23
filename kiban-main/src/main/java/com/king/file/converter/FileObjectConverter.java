package com.king.file.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.file.domain.entity.FileObject;
import com.king.file.domain.mapper.FileObjectMapper;
import com.king.file.dto.FileObjectDTO;
import com.king.file.vo.FileObjectVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 文件对象实体类转换器
 *
 * @author ZengL
 * @description 文件对象实体类转换器
 * @since 2024-05-08
 */
@Component
public class FileObjectConverter extends BaseConverter<FileObject, FileObjectDTO, FileObjectVO> {

    @Resource
    private FileObjectMapper fileObjectMapper;

    @Override
    public FileObject toModel(FileObjectDTO dto) {
        FileObject model;
        if (dto.isNew()) {
            model = new FileObject();
        } else {
            model = this.fileObjectMapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public FileObjectVO toVO(FileObject model) {
        FileObjectVO vo = new FileObjectVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
