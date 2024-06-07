package com.king.file.config;

import com.king.common.exception.KibanException;
import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ZengL
 */
@Configuration
@Slf4j
@ConditionalOnProperty(prefix = "fileStorage", name = "switch", havingValue = "minio")
public class MinioClientConfig {

    @Value("${fileStorage.minio.endpoint}")
    private String endpoint;
    @Value("${fileStorage.minio.accessKey}")
    private String accessKey;
    @Value("${fileStorage.minio.secretKey}")
    private String secretKey;
    @Value("${fileStorage.minio.bucketName}")
    private String bucketName;

    /**
     * 注入minio客户端
     *
     * @return minio 客户端
     */
    @Bean
    public MinioClient minioClient() {
        MinioClient minioClient = MinioClient.builder()
                .endpoint(this.endpoint)
                .credentials(this.accessKey, this.secretKey)
                .build();
        try {
            boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(this.bucketName).build());
            if (!exists) {
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(this.bucketName).build());
            }
        } catch (Exception e) {
            log.error("----------创建bucket失败", e);
            throw new KibanException("MinioClient初始化失败");
        }
        return minioClient;
    }
}

