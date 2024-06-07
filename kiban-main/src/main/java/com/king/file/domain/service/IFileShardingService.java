package com.king.file.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.king.file.domain.entity.FileSharding;
import com.king.file.vo.ShardingMergeVO;
import com.king.file.vo.ShardingUploadVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文件分片服务类
 *
 * @author ZengL
 * @description 文件分片服务类
 * @since 2024-05-28
 */
public interface IFileShardingService extends IService<FileSharding> {


    /**
     * 分片上传
     *
     * @param index         当前分片序号
     * @param totalSharding 总分片数
     * @param fileMd5       当前分片MD5
     * @param featureMd5    总文件特征MD5
     * @param file          当前分片内容
     * @return 文件信息
     */
    ShardingUploadVO shardingUpload(int index, int totalSharding, String fileMd5, String featureMd5, MultipartFile file);

    /**
     * 分片上传
     *
     * @param featureMd5 文件总md5
     * @return 合并结果
     */
    ShardingMergeVO shardingMerge(String featureMd5);

    /**
     * 分片删除
     *
     * @param featureMd5 文件总md5
     */
    void shardingDelete(String featureMd5);
}
