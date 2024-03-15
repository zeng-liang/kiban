package com.king.minio.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author ZengL
 * @date 2023-05-12 14:05
 */
@Data
public class MinioServer {

    /**
     * 服务节点标识
     */
    private String commitID;

    /**
     * minio driver 信息
     */
    private List<MinioDriver> drives;

    /**
     * 服务节点名称
     */
    private String endpoint;

    /**
     * 各服务节点运行状态信息,如：
     * "minio1:9000": "online",
     * "minio2:9000": "online",
     * "minio3:9000": "online"
     */
    private Map<String, String> network;

    /**
     *
     */
    private Integer poolNumber;

    /**
     * 服务运行状态 ：online、Offline
     */
    private String state;

    /**
     * 服务节点运行时间 ，单位 秒
     */
    private long uptime;

    /**
     * 版本
     */
    private String version;

}
