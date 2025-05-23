package com.king.common.model;

import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ZengL
 * @description 非自增数据库转换器
 * @since 2022-11-30
 */
public abstract class BaseAssignIdConverter<Model, DTO, VO> {

    /**
     * DTO转换到Model
     *
     * @param dto DTO
     * @return Model
     */
    public abstract Model toModel(final DTO dto);

    /**
     * Model转换到DTO
     *
     * @param model Model
     * @return DTO
     */
    public abstract VO toVO(final Model model);

    /**
     * DTO列表转换到Model列表
     */
    public final List<Model> toListModel(final List<DTO> dtoList) {
        return dtoList.stream().map(this::toModel).collect(Collectors.toList());
    }

    /**
     * Model列表转换到VO列表
     */
    public final List<VO> toListDTO(final List<Model> modelList) {
        if (CollectionUtils.isEmpty(modelList)) {
            return Collections.emptyList();
        }
        return modelList.stream().map(this::toVO).collect(Collectors.toList());
    }

}
