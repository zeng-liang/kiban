package com.king.common.utils;

import java.util.regex.Pattern;


/**
 * @author ZengL
 */
public class UrlUtil {

    public static boolean urlMatch(String definitionUrl, String url) {
        return Pattern.matches("^" + definitionUrl + "$", url);
    }

    public static void main(String[] args) {
        String url = "/user/1"; // 输入的URL
        String interfaceDefinition = "/user/*.*"; // 接口定义
        System.out.println(urlMatch(interfaceDefinition, url));
    }
}
