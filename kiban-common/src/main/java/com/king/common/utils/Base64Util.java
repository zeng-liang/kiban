package com.king.common.utils;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Base64工具
 *
 * @author ZengL
 * @date 2018/8/21 15:14
 */
public class Base64Util {

    private Base64Util() {
    }

    /**
     * 加密JDK1.8
     *
     * @param str str
     * @return java.lang.String
     * @date 2018/8/21 15:28
     */
    public static String encode(String str) {
        byte[] encodeBytes = Base64.getEncoder().encode(str.getBytes(StandardCharsets.UTF_8));
        return new String(encodeBytes);
    }

    /**
     * 解密JDK1.8
     *
     * @param str str
     * @return java.lang.String
     * @date 2018/8/21 15:28
     */
    public static String decode(String str) throws UnsupportedEncodingException {
        byte[] decodeBytes = Base64.getDecoder().decode(str.getBytes(StandardCharsets.UTF_8));
        return new String(decodeBytes);
    }

}
