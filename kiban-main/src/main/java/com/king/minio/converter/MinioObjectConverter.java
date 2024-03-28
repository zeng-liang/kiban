package com.king.minio.converter;

import com.king.common.constants.enums.CommCode;
import com.king.common.exception.KibanException;
import com.king.common.model.BaseConverter;
import com.king.minio.domain.entity.MinioObject;
import com.king.minio.domain.mapper.MinioObjectMapper;
import com.king.minio.dto.MinioObjectDTO;
import com.king.minio.vo.MinioObjectVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @author ZengL
 * @since: 2022/12/30
 * @description: minio对象转换器
 */
@Component
public class MinioObjectConverter extends BaseConverter<MinioObject, MinioObjectDTO, MinioObjectVO> {
    @Resource
    private MinioObjectMapper minioObjectMapper;

    @Override
    public MinioObject toModel(MinioObjectDTO dto) {
        MinioObject model;
        if (dto.isNew()) {
            model = new MinioObject();
        } else {
            model = this.minioObjectMapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public MinioObjectVO toVO(MinioObject model) {
        MinioObjectVO vo = new MinioObjectVO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}