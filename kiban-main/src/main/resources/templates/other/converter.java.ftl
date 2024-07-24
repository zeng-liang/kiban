package ${package.Parent}.converter;

import com.king.common.model.BaseConverter;
import org.springframework.stereotype.Component;
import org.springframework.beans.BeanUtils;
import ${package.Entity}.${entity};
import ${package.Parent}.dto.${entity}DTO;
import ${package.Parent}.vo.${entity}VO;

/**
 * ${table.comment!}实体类转换器
 *
 * @author ${author}
 * @description ${table.comment!}实体类转换器
 * @since ${date}
 */
@Component
public class ${entity}Converter extends BaseConverter<${entity}, ${entity}DTO, ${entity}VO> {

    @Resource
    private ${entity}Mapper ${table.entityPath}Mapper;

    @Override
    public ${entity} toModel(${entity}DTO dto) {
        ${entity} model;
        if (dto.isNew()) {
            model = new ${entity}();
        } else {
            model = this.${table.entityPath}Mapper.selectById(dto.getId());
            if (model == null) {
                throw new KibanException(CommCode.DATA_NOT_FOUND);
            }
        }
        BeanUtils.copyProperties(dto, model);
        return model;
    }

    @Override
    public ${entity}VO toVO(${entity} model) {
        ${entity}VO vo = new ${entity}VO();
        BeanUtils.copyProperties(model, vo);
        return vo;
    }
}
