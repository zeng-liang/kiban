package com.king.common.utils;

import cn.hutool.crypto.digest.DigestUtil;
import com.google.common.hash.Hashing;
import com.google.common.io.Files;
import com.king.common.constants.BizConstant;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import static com.king.common.constants.RedisConstant.FILE_SIGN_TYPE;


/**
 * @author ZengL
 */
@Slf4j
public class FileSignUtil {


    private static final String HEX_FORMAT = "%02x";
    private static final int BUFFER_SIZE = 8192;


    /**
     * 获取上传文件的md5
     *
     * @param file 文件
     * @return md5
     */
    public static String getMD5(MultipartFile file) {
        String fileMd5Value = "";
        if (file == null) {
            log.warn("当前上传的文件为空，获取md5失败！");
            return fileMd5Value;
        }
        try {
            fileMd5Value = getMd5ByByte(file.getBytes());
        } catch (Exception e) {
            log.error("getMD5 MultipartFile获取md5出错！", e);
        }
        return fileMd5Value;
    }

    /**
     * 获取文件的算法签名
     *
     * @param file 文件
     * @return md5或sha3
     */
    public static String getFileSign(MultipartFile file) {
        if (file == null) {
            log.warn("获取文件不存在！");
            return "";
        }
        if (BizConstant.SHA3_ALGORITHM.equals(RedisUtil.get(FILE_SIGN_TYPE))) {
            try {
                return getSha3ByFileStream(file.getInputStream());
            } catch (IOException e) {
                log.error("SHA3签名获取文件流异常：", e);
            }
        } else {
            return getMD5(file);
        }
        return "";
    }

    /**
     * 获取文件 md5 值
     *
     * @param data 文件的byte数据
     * @return 返回文件 md5 值
     */
    private static String getMd5ByByte(byte[] data) {
        String fileMd5Value = "";
        if (data == null || data.length == 0) {
            log.warn("获取md5值，当前文件数据为空！");
            return fileMd5Value;
        }
        try {
            MessageDigest md5 = MessageDigest.getInstance("MD5");
            byte[] digest = md5.digest(data);
            StringBuilder hexValue = new StringBuilder(16);
            for (byte b : digest) {
                int val = ((int) b) & 0xff;
                if (val < 16) {
                    hexValue.append("0");
                }
                hexValue.append(Integer.toHexString(val));
            }
            fileMd5Value = hexValue.toString();
        } catch (Exception e) {
            log.error("getMD5 MultipartFile获取md5出错！", e);
        }
        return fileMd5Value;
    }

    /**
     * 获取文件的 md5
     *
     * @param path 路径（包含文件名）
     * @return 返回文件的 md5 值
     */
    public static String getMD5(String path) {
        String fileMd5Value = "";
        if (StringUtils.isBlank(path)) {
            log.warn("获取文件md5值为空！，当前文件：{}", path);
            return fileMd5Value;
        }
        return getMd5ByFile(new File(path));
    }

    /**
     * 获取文件的算法签名
     *
     * @param path 路径（包含文件名）
     * @return 返回文件的签名值
     */
    public static String getFileSign(String path) {
        if (StringUtils.isBlank(path)) {
            log.warn("获取文件路径为空！");
            return "";
        }
        String md5 = "";
        try {
            File file = new File(path);
            if (!file.exists()) {
                log.warn("获取文件路径不存在！，当前文件：{}", path);
                return "";
            }
            if (BizConstant.SHA3_ALGORITHM.equals(RedisUtil.get(FILE_SIGN_TYPE))) {
                md5 = getSha3ByFile(file);
            } else {
                md5 = getMd5ByFile(new File(path));
            }
        } catch (Exception e) {
            log.error("获取:{} 文件 md5 出错！", path, e);
        }
        return md5;
    }

    /**
     * 通过流的方式计算md5
     *
     * @param inputStream 文件流
     * @return md5
     */
    public static String getFileSign(InputStream inputStream) {
        String md5 = "";
        try {
            if (BizConstant.SHA3_ALGORITHM.equals(RedisUtil.get(FILE_SIGN_TYPE))) {
                md5 = getSha3ByFileStream(inputStream);
            } else {
                md5 = getMd5ByFileStream(inputStream);
            }
        } catch (Exception e) {
            log.error("获取:{} 文件 md5 出错！", inputStream, e);
        }
        return md5;
    }

    /**
     * 通过文件获取 md5
     *
     * @param file 待获取 md5 的文件
     * @return 返回文件的 md5 值
     */
    private static String getMd5ByFile(File file) {
        String fileMd5Value = "";
        if (file == null) {
            log.warn("获取文件 md5值,当前文件为空！");
            return fileMd5Value;
        }
        try {
            fileMd5Value = Files.asByteSource(file).hash(Hashing.md5()).toString();
        } catch (IOException e) {
            log.error("获取文件md5出错！", e);
        }
        return fileMd5Value;
    }

    private static String getMd5ByFileStream(InputStream fis) {
        return DigestUtil.md5Hex(fis);
    }


    /**
     * 通过文件获取 SHA-3
     *
     * @param file 待获取 SHA-3 的文件
     * @return 返回文件的 SHA-3 值
     */
    private static String getSha3ByFile(File file) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA3-256");
            FileInputStream fis = new FileInputStream(file);
            byte[] buffer = new byte[1024];
            int read = 0;
            while ((read = fis.read(buffer)) != -1) {
                digest.update(buffer, 0, read);
            }
            byte[] hash = digest.digest();
            return bytesToHex(hash);
        } catch (Exception e) {
            log.error("获取文件SHA3出错！", e);
        }
        return "";
    }

    /**
     * 通过文件获取 SHA-3
     *
     * @param fis 待获取 SHA-3 的文件流
     * @return 返回文件的 SHA-3 值
     */
    private static String getSha3ByFileStream(InputStream fis) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA3-256");
            byte[] buffer = new byte[1024];
            int read = 0;
            while ((read = fis.read(buffer)) != -1) {
                digest.update(buffer, 0, read);
            }
            byte[] hash = digest.digest();
            return bytesToHex(hash);
        } catch (Exception e) {
            log.error("获取文件流SHA3出错！", e);
        }
        return "";
    }

    /**
     * 获取文件的特征MD5
     * 计算文件的一部分md5 10M
     * 使用文件内容和文件大小一起计算
     *
     * @param file 文件
     * @return 部分md5
     */
    public static String getFeatureMd5(File file) {
        long offset = 0;
        long length = 10 * 1024 * 1024;
        String fileMd5 = "";
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            // 将文件长度转换为字节并添加到哈希计算中
            String fileLengthString = String.valueOf(file.length());
            byte[] fileLengthBytes = fileLengthString.getBytes(StandardCharsets.UTF_8);
            md.update(fileLengthBytes);
            try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
                byte[] buffer = new byte[1024];
                int read;
                long totalRead = 0;

                raf.seek(offset);
                while (totalRead < length && (read = raf.read(buffer)) != -1) {
                    int toRead = (int) Math.min(read, length - totalRead);
                    md.update(buffer, 0, toRead);
                    totalRead += toRead;
                }
            }
            fileMd5 = bytesToHex(md.digest());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return fileMd5;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format(HEX_FORMAT, b));
        }
        return sb.toString();
    }

    public static String getChunkMd5(MultipartFile file) {
        return getMD5(file);
    }

    public static void main(String[] args) {
        System.out.println(getFeatureMd5(new File("D:\\test\\file\\OCR文件扫描超时文件.pdf")));
    }

}
