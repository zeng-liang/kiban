package com.king.file.dto;

import lombok.Data;
import lombok.ToString;

/**
 * 附件表对象
 *
 * @author 翟盼
 * @date 2023-11-15
 */
@Data
@ToString
public class FileStorageDTO {
    private static final long serialVersionUID = 1L;
    private String contentType;//上传附件类型
    private int index; //第几片
    private long start; //从哪个坐标开始写入
    private long chunkSize;//当前分片size
    private int shardingSize;//分片个数

    public FileStorageDTO() {
    }

    public FileStorageDTO(String contentType, int index, long start, long chunkSize, int shardingSize) {
        this.contentType = contentType;
        this.index = index;
        this.start = start;
        this.chunkSize = chunkSize;
        this.shardingSize = shardingSize;
    }
}
