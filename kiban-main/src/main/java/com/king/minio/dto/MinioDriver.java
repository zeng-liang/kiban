package com.king.minio.dto;

import lombok.Data;

/**
 * @author ZengL
 * @date 2023-05-12 14:10
 */
@Data
public class MinioDriver {

    /**
     * driver 可用磁盘存储大小，单位为 Byte
     */
    private long availableSpace;

    /**
     * driver 挂载的磁盘路径，如：/data1
     */
    private String drivePath;

    /**
     * driver 服务暴露的地址，如：http://minio2:9000/data1
     */
    private String endpoint;

    /**
     * driver 节点运行状态： ok
     */
    private String state;

    /**
     * driver 磁盘总存储大小，单位为 Byte
     */
    private long totalSpace;

    /**
     * driver 已使用磁盘存储大小，单位为 Byte
     */
    private long usedSpace;

    /**
     * 唯一标识
     */
    private String uuid;
}
