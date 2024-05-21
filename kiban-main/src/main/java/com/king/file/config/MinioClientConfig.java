package com.king.file.config;

import io.minio.MinioClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ZengL
 */
@Configuration
@Slf4j
public class MinioClientConfig {

    @Value("${fileStorage.minio.endpoint}")
    private String endpoint;
    @Value("${fileStorage.minio.accessKey}")
    private String accessKey;
    @Value("${fileStorage.minio.secretKey}")
    private String secretKey;

    /**
     * 注入minio客户端
     *
     * @return minio 客户端
     */
    @Bean
    public MinioClient minioClient() {
        log.info(">>>>>>>>>>> minioClient config init.");
        return MinioClient.builder()
                .endpoint(this.endpoint)
                .credentials(this.accessKey, this.secretKey)
                .build();
    }
}

