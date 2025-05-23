package com.king.file.handler;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.write.handler.AbstractRowWriteHandler;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.holder.WriteTableHolder;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import org.apache.poi.ss.usermodel.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author ZengL
 * @description 自定义行高列宽处理器
 * @date 2023-05-12 13:00
 */
public class CustomRowHeightColWidthHandler extends AbstractRowWriteHandler {
    /**
     * sheet名称KEY
     */
    public static final String KEY_SHEET_NAME = "sheetName";
    /**
     * 行号key
     */
    public static final String KEY_ROW_INDEX = "rowIndex";
    /**
     * 列号key
     */
    public static final String KEY_COL_INDEX = "colIndex";
    /**
     * 行高key
     */
    public static final String KEY_ROW_HEIGHT = "rowHeight";
    /**
     * 列宽key
     */
    public static final String KEY_COL_WIDTH = "colWidth";
    /**
     * sheet页名称列表
     */
    private List<String> sheetNameList;
    /**
     * 列宽信息
     */
    private List<Map<String, Object>> colWidthList = new ArrayList<>();

    /**
     * 行高信息
     */
    private List<Map<String, Object>> rowHeightList = new ArrayList<>();

    /**
     * 创建行高信息
     *
     * @param sheetName sheet页名称
     * @param rowIndex  行号
     * @param rowHeight 行高
     * @return 信息
     */
    public static Map<String, Object> createRowHeightMap(String sheetName, Integer rowIndex, Float rowHeight) {
        return createRowHeightColWidthMap(sheetName, rowIndex, rowHeight, null, null);
    }

    /**
     * 创建列宽信息
     *
     * @param sheetName sheet页名称
     * @param colIndex  列号
     * @param colWidth  列宽
     * @return 信息
     */
    public static Map<String, Object> createColWidthMap(String sheetName, Integer colIndex, Integer colWidth) {
        return createRowHeightColWidthMap(sheetName, null, null, colIndex, colWidth);
    }

    /**
     * 创建行高列宽信息
     *
     * @param sheetName sheet页名称
     * @param rowIndex  行号
     * @param rowHeight 行高
     * @param colIndex  列号
     * @param colWidth  列宽
     * @return 信息
     */
    public static Map<String, Object> createRowHeightColWidthMap(String sheetName, Integer rowIndex, Float rowHeight, Integer colIndex, Integer colWidth) {
        Map<String, Object> map = new HashMap<>(16);
        //sheet页名称
        map.put(KEY_SHEET_NAME, sheetName);
        //显示行号
        map.put(KEY_ROW_INDEX, rowIndex);
        //行高
        map.put(KEY_ROW_HEIGHT, rowHeight);
        //显示列号
        map.put(KEY_COL_INDEX, colIndex);
        //列宽
        map.put(KEY_COL_WIDTH, colWidth);
        return map;
    }

    /**
     * 自定义行高列宽适配器构造方法
     *
     * @param rowHeightColWidthList 行高列宽信息
     */
    public CustomRowHeightColWidthHandler(List<Map<String, Object>> rowHeightColWidthList) {
        if (rowHeightColWidthList == null || rowHeightColWidthList.size() <= 0) {
            return;
        }
        rowHeightColWidthList = rowHeightColWidthList.stream().filter(x ->
                //判断sheet名称KEY是否存在
                x.containsKey(KEY_SHEET_NAME) && x.get(KEY_SHEET_NAME) != null
                        && StrUtil.isNotBlank(x.get(KEY_SHEET_NAME).toString())
                        //判断列索引KEY是否存在
                        && x.containsKey(KEY_COL_INDEX)
                        //判断行索引KEY是否存在
                        && x.containsKey(KEY_ROW_INDEX)
                        //判断行高KEY是否存在
                        && x.containsKey(KEY_ROW_HEIGHT)
                        //判断列宽KEY是否存在
                        && x.containsKey(KEY_COL_WIDTH)).collect(Collectors.toList());
        //填充行高信息
        this.rowHeightList = rowHeightColWidthList.stream().filter(x ->
                x.get(KEY_ROW_INDEX) != null && x.get(KEY_ROW_HEIGHT) != null).collect(Collectors.toList());
        //填充列宽信息
        this.colWidthList = rowHeightColWidthList.stream().filter(x ->
                x.get(KEY_COL_INDEX) != null && x.get(KEY_COL_WIDTH) != null).collect(Collectors.toList());
        //获取sheet页名称
        this.sheetNameList = this.rowHeightList.stream().map(x -> x.get(KEY_SHEET_NAME).toString()).distinct().collect(Collectors.toList());
        this.sheetNameList.addAll(this.colWidthList.stream().map(x -> x.get(KEY_SHEET_NAME).toString()).distinct().collect(Collectors.toList()));
        this.sheetNameList = this.sheetNameList.stream().distinct().collect(Collectors.toList());
    }

    @Override
    public void afterRowDispose(WriteSheetHolder writeSheetHolder, WriteTableHolder writeTableHolder,
                                Row row, Integer relativeRowIndex, Boolean isHead) {
        Sheet sheet = writeSheetHolder.getSheet();
        //不需要设置行高列宽，或者当前sheet页不需要设置行高列宽
        if ((CollectionUtil.isEmpty(this.rowHeightList) && CollectionUtil.isEmpty(this.colWidthList))) {
            return;
        }
        if (!this.sheetNameList.contains(sheet.getSheetName())) {
            return;
        }
        //获取当前sheet页当前行的行高信息
        List<Map<String, Object>> sheetRowHeightMapList = this.rowHeightList.stream().filter(x ->
                StrUtil.equals(x.get(KEY_SHEET_NAME).toString(), sheet.getSheetName())
                        && (int) x.get(KEY_ROW_INDEX) == relativeRowIndex).collect(Collectors.toList());
        for (Map<String, Object> map : sheetRowHeightMapList) {
            //行号
            Integer rowIndex = (Integer) map.get(KEY_ROW_INDEX);
            //行高
            Float rowHeight = (Float) map.get(KEY_ROW_HEIGHT);
            //设置行高
            if (rowIndex != null && rowHeight != null) {
                row.setHeightInPoints(rowHeight);
            }
        }
        //获取当前sheet页的列宽信息
        List<Map<String, Object>> sheetColWidthMapList = this.colWidthList.stream().filter(x ->
                StrUtil.equals(x.get(KEY_SHEET_NAME).toString(), sheet.getSheetName())).collect(Collectors.toList());
        for (Map<String, Object> map : sheetColWidthMapList) {
            //列号
            Integer colIndex = (Integer) map.get(KEY_COL_INDEX);
            //列宽
            Integer colWidth = (Integer) map.get(KEY_COL_WIDTH);
            //设置列宽
            if (colIndex != null && colWidth != null) {
                sheet.setColumnWidth(colIndex, colWidth * 256);
            }
        }
        //删除已添加的行高信息
        this.rowHeightList.removeAll(sheetRowHeightMapList);
        //删除已添加的列宽信息
        this.colWidthList.removeAll(sheetColWidthMapList);
        //重新获取要添加的sheet页姓名
        this.sheetNameList = this.rowHeightList.stream().map(x -> x.get(KEY_SHEET_NAME).toString()).distinct().collect(Collectors.toList());
        this.sheetNameList.addAll(this.colWidthList.stream().map(x -> x.get(KEY_SHEET_NAME).toString()).distinct().collect(Collectors.toList()));
        this.sheetNameList = this.sheetNameList.stream().distinct().collect(Collectors.toList());
    }


    /**
     * 自定义表格的标题和内容的样式
     *
     * @return 样式
     */
    public static HorizontalCellStyleStrategy setHorizontalCellStyleStrategy() {
        // 头的策略
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        // 内容的策略
        WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
        //设置 自动换行
        contentWriteCellStyle.setWrapped(true);
        //设置 垂直居中
        contentWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        //设置 水平居中
        contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        //设置边框样式
        contentWriteCellStyle.setBorderLeft(BorderStyle.THIN);
        contentWriteCellStyle.setBorderTop(BorderStyle.THIN);
        contentWriteCellStyle.setBorderRight(BorderStyle.THIN);
        contentWriteCellStyle.setBorderBottom(BorderStyle.THIN);
        return new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle);
    }

}
