package com.king.minio.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author ZengL
 * @description minio上传dto
 * @since 2023/4/27
 */
@Data
public class MinioUploadDTO {
    /**
     * 文件路径
     */
    String filePath;
    /**
     * 文件列表
     */
    List<MultipartFile> files;
}
