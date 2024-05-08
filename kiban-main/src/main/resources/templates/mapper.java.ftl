package ${package.Service};

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import ${package.Entity}.${entity};
import org.apache.ibatis.annotations.Mapper;

/**
 * ${table.comment!}Mapper 接口
 *
 * @author      ${author}
 * @description ${table.comment!}Mapper 接口
 * @since       ${date}
 */
@Mapper
public interface ${table.mapperName} extends BaseMapper<${entity}> {

}
