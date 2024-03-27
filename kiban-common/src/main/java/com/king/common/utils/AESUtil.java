package com.king.common.utils;

import com.king.common.exception.KibanException;
import org.apache.commons.lang3.StringUtils;

import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

import static com.king.common.constants.CommCode.DATA_IS_WRONG;

/**
 * AES加解密工具
 *
 * @author ZengL
 */

public class AESUtil {

    public static final String DEFAULT_PASSWORD = "432D03C02BC7182AE19E9139EB6E837B";

    /**
     * 文件file进行加密并保存目标文件destFile中
     *
     * @param file     要加密的文件 如c:/test/srcFile.txt
     * @param destFile 加密后存放的文件名 如c:/加密后文件.txt
     */
    public static void encryptFile(String file, String destFile, String password) throws Exception {
        Cipher cipher = initAesCipher(password, Cipher.ENCRYPT_MODE);
        //大文件会出现内存溢出，因此使用流
        InputStream is = new FileInputStream(file);
        OutputStream out = new FileOutputStream(destFile);
        CipherInputStream cis = new CipherInputStream(is, cipher);
        byte[] buffer = new byte[1024];
        int r;
        while ((r = cis.read(buffer)) > 0) {
            out.write(buffer, 0, r);
        }
        cis.close();
        is.close();
        out.close();
    }

    /**
     * 文件流加密
     *
     * @param inputStream  文件流
     * @param outputStream 加密后的文件流
     * @param password     密码
     */
    public static void encryptFile(InputStream inputStream, OutputStream outputStream, String password) throws Exception {
        Cipher cipher = initAesCipher(password, Cipher.ENCRYPT_MODE);
        try {
            // 创建加密流
            CipherInputStream cipherInputStream = new CipherInputStream(inputStream, cipher);
            int isRead;
            byte[] cacheBuffer = new byte[1024];
            // 加密流写入文件
            while ((isRead = cipherInputStream.read(cacheBuffer, 0, cacheBuffer.length)) != -1) {
                outputStream.write(cacheBuffer, 0, isRead);
            }
            cipherInputStream.close();
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
            if (outputStream != null) {
                outputStream.flush();
                outputStream.close();
            }
        }
    }

    /**
     * @param file     已加密的文件 如c:/加密后文件.txt
     * @param dest     解密后存放的文件名 如c:/ test/解密后文件.txt
     * @param password 密码
     * @throws Exception 异常
     */
    public static void decryptFile(String file, String dest, String password) throws Exception {
        Cipher cipher = initAesCipher(password, Cipher.DECRYPT_MODE);
        InputStream is = new FileInputStream(file);
        OutputStream out = new FileOutputStream(dest);
        CipherOutputStream cos = new CipherOutputStream(out, cipher);
        byte[] buffer = new byte[1024];
        int r;
        while ((r = is.read(buffer)) >= 0) {
            cos.write(buffer, 0, r);
        }
        cos.close();
        out.close();
        is.close();
    }

    /**
     * @param inputStream  输入流
     * @param outputStream 输出流
     * @param password     密码
     * @throws Exception 异常
     */
    public static void decryptFile(InputStream inputStream, OutputStream outputStream, String password) throws Exception {
        Cipher cipher = initAesCipher(password, Cipher.DECRYPT_MODE);
        try {
            // 创建解密流
            CipherOutputStream cipherOutputStream = new CipherOutputStream(outputStream, cipher);
            int isRead;
            byte[] cacheBuffer = new byte[1024 * 1024];
            while ((isRead = inputStream.read(cacheBuffer, 0, cacheBuffer.length)) != -1) {
                cipherOutputStream.write(cacheBuffer, 0, isRead);
            }
            cipherOutputStream.flush();
            cipherOutputStream.close();
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
            if (outputStream != null) {
                outputStream.flush();
                outputStream.close();
            }
        }
    }

    /**
     * 初始化秘钥
     *
     * @param password    密码
     * @param decryptMode 方式
     * @return 秘钥
     * @throws NoSuchAlgorithmException 异常
     * @throws NoSuchPaddingException   异常
     * @throws InvalidKeyException      异常
     */
    private static Cipher initAesCipher(String password, int decryptMode) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException {
        if (StringUtils.isBlank(password)) {
            password = getDefaultPass();
        }
        // 创建AES的Key生产者
        KeyGenerator kGen = KeyGenerator.getInstance("AES");
        // 利用用户密码作为随机数初始化出128位的key生产者
        SecureRandom random = SecureRandom.getInstance("SHA1PRNG");
        random.setSeed(password.getBytes());
        kGen.init(128, random);
        // 加密没关系，SecureRandom是生成安全随机数序列，password.getBytes()是种子，只要种子相同，序列就一样，所以解密只要有password就行
        // 根据用户密码，生成一个密钥
        SecretKey secretKey = kGen.generateKey();
        // 返回基本编码格式的密钥，如果此密钥不支持编码，则返回null。
        byte[] enCodeFormat = secretKey.getEncoded();
        // 转换为AES专用密钥
        SecretKeySpec key = new SecretKeySpec(enCodeFormat, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(decryptMode, key);
        return cipher;
    }

    /**
     * 字符串加密
     *
     * @param content  加密内容
     * @param password 密码
     * @return 加密结果
     */
    public static String encrypt(String content, String password) {
        try {
            Cipher cipher = initAesCipher(password, Cipher.ENCRYPT_MODE);
            byte[] raw = content.getBytes();
            byte[] bytes = cipher.doFinal(raw);
            return parseByte2HexStr(bytes);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 字符串解密
     *
     * @param encryptContent 加密内容
     * @param password       密码
     * @return 解密结果
     */
    public static String decrypt(String encryptContent, String password) {
        try {
            if (StringUtils.isBlank(encryptContent)) {
                throw new KibanException(DATA_IS_WRONG);
            }
            Cipher cipher = initAesCipher(password, Cipher.DECRYPT_MODE);
            byte[] decryptFrom = parseHexStr2Byte(encryptContent);
            byte[] bytes = cipher.doFinal(decryptFrom);
            return new String(bytes);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 将16进制转换为二进制
     *
     * @param hexStr 16进制数据
     * @return 二进制数据
     */
    public static byte[] parseHexStr2Byte(String hexStr) {
        byte[] result = new byte[hexStr.length() / 2];
        for (int i = 0; i < hexStr.length() / 2; i++) {
            int high = Integer.parseInt(hexStr.substring(i * 2, i * 2 + 1), 16);
            int low = Integer.parseInt(hexStr.substring(i * 2 + 1, i * 2 + 2),
                    16);
            result[i] = (byte) (high * 16 + low);
        }
        return result;
    }

    /**
     * 将二进制转换成16进制
     *
     * @param buf 二进制数据
     * @return 16进制数据
     */
    public static String parseByte2HexStr(byte[] buf) {
        StringBuilder sb = new StringBuilder();
        for (byte b : buf) {
            String hex = Integer.toHexString(b & 0xFF);
            if (hex.length() == 1) {
                hex = '0' + hex;
            }
            sb.append(hex.toUpperCase());
        }
        return sb.toString();
    }

    /**
     * 内置一个默认的秘钥
     *
     * @return 默认的秘钥 uuid
     */
    private static String getDefaultPass() {
        return DEFAULT_PASSWORD;
    }


    public static void main(String[] args) {
        //
        String content = "待加密数据";
        String encrypt = encrypt(content, null);
        String decrypt = decrypt(encrypt, null);
        System.out.println(encrypt);
        System.out.println(decrypt);
        //AESUtil.decrypt("F:\\dev_74-work-72-000000613567647.docx", "F:\\abc.docx", "dev_74-work-72-000000613567647.docx");
    }
}
