package ${package.Service};

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import ${package.Entity}.${entity};
import ${superServiceClassPackage};

/**
 * ${table.comment!}服务类
 *
 * @author      ${author}
 * @description ${table.comment!}服务类
 * @since       ${date}
 */
public interface ${table.serviceName} extends ${superServiceClass}<${entity}> {

    /**
     * 分页查询
     *
     * @param condition 查询条件
     * @return 分页数据
     */
    Page<${entity}> page(${entity}PageCondition condition);
}
