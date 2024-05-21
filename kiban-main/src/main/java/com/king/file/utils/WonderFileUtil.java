package com.king.file.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.io.unit.DataSizeUtil;
import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.digest.MD5;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.MessageDigest;
import java.util.regex.Matcher;


@Slf4j
public class WonderFileUtil {

    /**
     * 将路径转换为当前操作系统可以识别的路径
     *
     * @param path 路径
     * @return 操作系统可以识别的路径
     */
    public static String formatPath(String path) {
        return path.replaceAll("[\\/]+", Matcher.quoteReplacement(File.separator));
    }

    /**
     * 直接转成 "/"
     *
     * @param path 路径
     * @return linux路径
     */
    public static String formatPathLinux(String path) {
        return path.replaceAll("\\\\", "/");
    }


    /**
     * 计算文件特征 md5  ,用于大于1GB文件秒传信息
     *
     * @param path 路径
     * @return 特征值
     */
    public static String computeFileFeatureMd5(String path) {
        long start = System.currentTimeMillis();
        //分片个数
        int shardLen = 10000;
        //分片之后计算的文件大小总量
        long md5Size = DataSizeUtil.parse("1GB");
        //单个分片需要计算的大小
        int shardSize = new BigDecimal(md5Size / shardLen).setScale(0, RoundingMode.DOWN).intValue();
        File fileSrc = new File(path);
        RandomAccessFile randomAccessFile = null;
        MD5 md5 = new MD5();
        MessageDigest digest = md5.getDigest();
        try {
            randomAccessFile = new RandomAccessFile(fileSrc, "r");
            byte[] bytes = new byte[shardSize];
            long totalLen = fileSrc.length();
            long segmentSize = new BigDecimal(totalLen / shardLen).setScale(0, RoundingMode.DOWN).longValue();
            for (int i = 0; i < shardLen; i++) {
                randomAccessFile.seek(i * segmentSize);
                int read = randomAccessFile.read(bytes);
                digest.update(bytes, 0, read);
            }
            long endSegmentStart = totalLen - shardSize;
            randomAccessFile.seek(endSegmentStart);
            int read = randomAccessFile.read(bytes);
            digest.update(bytes, 0, read);
            byte[] digest1 = digest.digest();
            long end = System.currentTimeMillis();
            log.info("特征md5计算耗时:[{}]", DateUtil.formatBetween(end - start));
            return HexUtil.encodeHexStr(digest1);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            IoUtil.close(randomAccessFile);
        }
    }

}
