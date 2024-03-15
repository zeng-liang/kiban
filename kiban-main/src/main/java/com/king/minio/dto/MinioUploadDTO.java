package com.king.minio.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * @author ZengL
 * @since: 2023/4/27
 * @description:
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
