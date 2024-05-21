package com.king.file.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author ZengL
 * @description 文件上传dto
 * @since 2023/4/27
 */
@Data
public class FileUploadDTO {
    /**
     * 文件路径
     */
    String featureMd5;
    /**
     * 文件列表
     */
    MultipartFile multipartFile;
}
