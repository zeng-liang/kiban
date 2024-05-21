package com.king.file.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.file.domain.entity.FileIndex;
import com.king.file.domain.mapper.FileIndexMapper;
import com.king.file.dto.FileIndexDTO;
import com.king.file.vo.FileIndexVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 文件对象关系实体类转换器
 *
 * @author ZengL
 * @description 文件对象关系实体类转换器
 * @since 2024-05-08
 */
@Component
public class FileIndexConverter extends BaseConverter<FileIndex, FileIndexDTO, FileIndexVO> {

    @Resource
    private FileIndexMapper fileIndexMapper;

    @Override
    public FileIndex toModel(FileIndexDTO dto) {
        FileIndex model;
        if (dto.isNew()) {
            model = new FileIndex();
        } else {
            model = this.fileIndexMapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public FileIndexVO toVO(FileIndex model) {
        FileIndexVO vo = new FileIndexVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
