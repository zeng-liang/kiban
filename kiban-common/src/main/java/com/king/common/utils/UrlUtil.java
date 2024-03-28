package com.king.common.utils;

import java.util.regex.Pattern;


/**
 * @author ZengL
 */
public class UrlUtil {

    public static boolean urlMatch(String definitionUrl, String url) {
        try {
            return Pattern.matches("^" + definitionUrl + "$", url);
        } catch (Exception ignored) {
        }
        return false;
    }

    public static void main(String[] args) {
        String url = "/user/1/2"; // 输入的URL no
        String url1 = "/user/1"; // 输入的URL yes
        String interfaceDefinition = "/user/*."; // 接口定义
        System.out.println(urlMatch(interfaceDefinition, url));
        System.out.println(urlMatch(interfaceDefinition, url1));
    }
}
