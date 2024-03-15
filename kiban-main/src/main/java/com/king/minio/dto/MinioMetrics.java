package com.king.minio.dto;

import lombok.Data;

import java.util.List;

/**
 * minio 监控基础信息
 * <p>
 * 示例：
 * {"buckets":2,"objects":227,"servers":[{"commitID":"cf52691959f6707337466d8c7d6c774c9ce4c6e6","drives":[{"availableSpace":111296905216,"drivePath":"/data1","endpoint":"http://minio2:9000/data1","state":"ok","totalSpace":256276803584,"usedSpace":144979898368,"uuid":"1f90546e-fe29-441b-a9d1-49f344ae9723"},{"availableSpace":111296905216,"drivePath":"/data2","endpoint":"http://minio2:9000/data2","state":"ok","totalSpace":256276803584,"usedSpace":144979898368,"uuid":"7006046d-922d-4693-9d35-0ad176d4db8c"}],"endpoint":"minio2:9000","network":{"minio1:9000":"online","minio2:9000":"online","minio3:9000":"online"},"poolNumber":1,"state":"online","uptime":101209,"version":"2022-09-01T23:53:36Z"},{"commitID":"cf52691959f6707337466d8c7d6c774c9ce4c6e6","drives":[{"availableSpace":136176881664,"drivePath":"/data1","endpoint":"http://minio3:9000/data1","state":"ok","totalSpace":256276803584,"usedSpace":120099921920,"uuid":"df96ae76-42ce-4227-bea2-66446a050df3"},{"availableSpace":136176881664,"drivePath":"/data2","endpoint":"http://minio3:9000/data2","state":"ok","totalSpace":256276803584,"usedSpace":120099921920,"uuid":"e2c6d25f-1007-4d35-968a-ba92cee4fc76"}],"endpoint":"minio3:9000","network":{"minio1:9000":"online","minio2:9000":"online","minio3:9000":"online"},"poolNumber":1,"state":"online","uptime":101209,"version":"2022-09-01T23:53:36Z"},{"commitID":"cf52691959f6707337466d8c7d6c774c9ce4c6e6","drives":[{"availableSpace":381057155072,"drivePath":"/data1","endpoint":"http://minio1:9000/data1","state":"ok","totalSpace":576099819520,"usedSpace":195042664448,"uuid":"407415d0-1574-4af8-8f05-c31807de3c2c"},{"availableSpace":381057155072,"drivePath":"/data2","endpoint":"http://minio1:9000/data2","state":"ok","totalSpace":576099819520,"usedSpace":195042664448,"uuid":"d82b2e08-0106-41f0-96e5-f2b8b0033fb2"}],"endpoint":"minio1:9000","network":{"minio1:9000":"online","minio2:9000":"online","minio3:9000":"online"},"poolNumber":1,"state":"online","uptime":92051,"version":"2022-09-01T23:53:36Z"}],"usage":1843606260,"widgets":null}
 *
 * @author ZengL
 * @date 2023-05-12 14:02
 */
@Data
public class MinioMetrics {

    /**
     * minio bucket 数量
     */
    private Integer buckets;

    /**
     * minio bucket 存储对象总数
     */
    private Integer objects;

    /**
     * minio 服务节点信息
     */
    private List<MinioServer> servers;

    /**
     * minio 已使用存储空间大小
     */
    private long usage;

    private String widgets;

}
