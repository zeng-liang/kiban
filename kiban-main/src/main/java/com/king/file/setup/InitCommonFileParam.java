package com.king.file.setup;

import cn.hutool.core.util.ObjectUtil;
import com.king.common.constants.RedisConstant;
import com.king.common.utils.RedisUtil;
import com.king.file.domain.service.IFileHandle;
import com.king.file.utils.MinioMetricsUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.concurrent.CompletableFuture;


/**
 * @author: ZengL
 * @description 初始化角色和权限的关系
 * @since 2024/3/7
 */
@Slf4j
@Component
@Order(2)
@Transactional(rollbackFor = Exception.class)
public class InitCommonFileParam implements CommandLineRunner {

    /**
     * MD5、SHA3
     */
    private static final String FILE_SIGN_TYPE = "MD5";
    /**
     * 1 local 2 s3
     */
    private static final String FILE_STORE_TYPE = "1";
    private static final String FILE_DESK_CAPACITY = "0";
    private static final String FILE_UPLOAD_DIR = "/opt/kiban/upload";
    private static final String FILE_BACKUP_DIR = "/opt/kiban/backup";
    private static final String FILE_TEMP_DIR = "/opt/kiban/tmp";
    private static final String FILE_SYSTEM_DIR = "/opt/kiban/system";

    @Resource
    private MinioMetricsUtil minioMetricsUtil;

    @Resource
    private IFileHandle fileHandle;


    @Override
    public void run(String... args) {
        CompletableFuture.runAsync(this::initCommonFileParam);
    }

    private void initCommonFileParam() {
        log.error("开始加载initCommonFileParam");
        this.filePaths();
        log.error("结束加载initCommonFileParam");
    }

    private void filePaths() {
        if (!RedisUtil.exist(RedisConstant.FILE_SIGN_TYPE)) {
            RedisUtil.set(RedisConstant.FILE_SIGN_TYPE, FILE_SIGN_TYPE);
        }
        if (!RedisUtil.exist(RedisConstant.FILE_STORE_TYPE)) {
            RedisUtil.set(RedisConstant.FILE_STORE_TYPE, FILE_STORE_TYPE);
        }
        if (!RedisUtil.exist(RedisConstant.FILE_DESK_CAPACITY)) {
            Long minioTotalApace = this.fileHandle.initDeskSize();
            if (ObjectUtil.isEmpty(minioTotalApace)) {
                minioTotalApace = Long.parseLong(FILE_DESK_CAPACITY);
            }
            RedisUtil.set(RedisConstant.FILE_DESK_CAPACITY, String.valueOf(minioTotalApace));
        }
        if (!RedisUtil.exist(RedisConstant.FILE_UPLOAD_DIR)) {
            RedisUtil.set(RedisConstant.FILE_UPLOAD_DIR, FILE_UPLOAD_DIR);
        }
        if (!RedisUtil.exist(RedisConstant.FILE_BACKUP_DIR)) {
            RedisUtil.set(RedisConstant.FILE_BACKUP_DIR, FILE_BACKUP_DIR);
        }
        if (!RedisUtil.exist(RedisConstant.FILE_TEMP_DIR)) {
            RedisUtil.set(RedisConstant.FILE_TEMP_DIR, FILE_TEMP_DIR);
        }
        if (!RedisUtil.exist(RedisConstant.FILE_SYSTEM_DIR)) {
            RedisUtil.set(RedisConstant.FILE_SYSTEM_DIR, FILE_SYSTEM_DIR);
        }

    }


}
