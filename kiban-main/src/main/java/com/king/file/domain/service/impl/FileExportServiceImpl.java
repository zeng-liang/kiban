package com.king.file.domain.service.impl;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.king.file.domain.service.IFileExportService;
import com.king.file.handler.CustomRowHeightColWidthHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.List;

import static com.king.common.constants.DateConstant.DATE_FORMAT_YMDHMS_EMPTY;

/**
 * @author ZengL
 * @description
 * @since 2024/5/21
 */
@Service
@Slf4j
public class FileExportServiceImpl implements IFileExportService {

    @Override
    public <T> void exportExcelData(String fileName, List<T> data, HttpServletResponse response) {
        if (StringUtils.isBlank(fileName)) {
            fileName = DATE_FORMAT_YMDHMS_EMPTY.format(new Date());
        }
        Class<?> incomingClass = data.get(0).getClass();
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
        response.setHeader("content-disposition", "attachment; filename=" + UriUtils.encode(fileName + ".xlsx", "UTF-8"));
        try {
            EasyExcel.write(response.getOutputStream(), incomingClass)
                    //框线、居中
                    .registerWriteHandler(CustomRowHeightColWidthHandler.setHorizontalCellStyleStrategy())
                    .sheet(fileName).doWrite(data);
        } catch (IOException ioException) {
            log.error(ioException.getMessage(), ioException);
        }
    }

    @Override
    public <T> void exportCsvData(String fileName, List<T> data, HttpServletResponse response) {
        if (StringUtils.isBlank(fileName)) {
            fileName = DATE_FORMAT_YMDHMS_EMPTY.format(new Date());
        }
        Class<?> incomingClass = data.get(0).getClass();
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
        response.setHeader("content-disposition", "attachment; filename=" + UriUtils.encode(fileName + ".csv", "UTF-8"));
        try {
            EasyExcel.write(response.getOutputStream(), incomingClass)
                    .excelType(ExcelTypeEnum.CSV)
                    .charset(Charset.forName("GBK"))
                    .sheet(fileName).doWrite(data);
        } catch (IOException ioException) {
            log.error(ioException.getMessage(), ioException);
        }
    }

}
