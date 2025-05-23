package com.king.file.domain.service;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 文件文件导出服务类
 *
 * @author ZengL
 * @description 文件文件导出服务类
 * @since 2024-05-08
 */
public interface IFileExportService {

    /**
     * 导出数据到excel
     *
     * @param fileName 文件名
     * @param data     数据
     * @param response 输出流
     * @param <T>      泛型
     */
    <T> void exportExcelData(String fileName, List<T> data, HttpServletResponse response);

    /**
     * 导出数据到csv
     *
     * @param fileName 文件名
     * @param data     数据
     * @param response 输出流
     * @param <T>      泛型
     */
    <T> void exportCsvData(String fileName, List<T> data, HttpServletResponse response);

}
