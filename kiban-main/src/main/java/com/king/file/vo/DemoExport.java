package com.king.file.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description 值班信息导出实体类
 * @author: ZengL
 * @since 2024/1/3
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@HeadRowHeight(30)
@ContentRowHeight(20)
public class DemoExport {

    @ColumnWidth(15)
    @ExcelProperty(value = "姓名")
    private String name;

    @ColumnWidth(15)
    @ExcelProperty(value = "性别")
    private String sexy;

}
