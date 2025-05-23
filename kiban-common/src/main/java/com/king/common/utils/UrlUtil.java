package com.king.common.utils;

import cn.hutool.core.util.ObjectUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;


/**
 * @author ZengL
 */
public class UrlUtil {

    public static boolean urlMatch(String definitionUrl, String url) {
        if (StringUtils.isEmpty(definitionUrl) || StringUtils.isBlank(url)) {
            return false;
        }
        if (definitionUrl.equals(url)) {
            return true;
        }
        try {
            return Pattern.matches("^" + definitionUrl + "$", url);
        } catch (Exception ignored) {
        }
        return false;
    }

    public static boolean urlMatch(Set<String> definitionUrls, String url) {
        if (CollectionUtils.isEmpty(definitionUrls) || StringUtils.isBlank(url)) {
            return false;
        }
        if (definitionUrls.contains(url)) {
            return true;
        }
        for (String definitionUrl : definitionUrls) {
            if (urlMatch(url, definitionUrl)) {
                return true;
            }
        }
        return false;
    }

    public static boolean urlMatch(List<String> definitionUrls, String url) {
        if (CollectionUtils.isEmpty(definitionUrls) || StringUtils.isBlank(url)) {
            return false;
        }
        if (definitionUrls.contains(url)) {
            return true;
        }
        HashSet<String> hashSet = new HashSet<>(definitionUrls);
        for (String definitionUrl : hashSet) {
            if (urlMatch(url, definitionUrl)) {
                return true;
            }
        }
        return false;
    }

    public static boolean urlMatch(String[] definitionUrls, String url) {
        if (ObjectUtil.isEmpty(definitionUrls) || StringUtils.isBlank(url)) {
            return false;
        }
        HashSet<String> hashSet = new HashSet<>(Arrays.asList(definitionUrls));
        if (hashSet.contains(url)) {
            return true;
        }
        for (String definitionUrl : hashSet) {
            if (urlMatch(url, definitionUrl)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String url = "/user/1/2"; // 输入的URL no
        String url1 = "/user/1"; // 输入的URL yes
        String interfaceDefinition = "/user/1"; // 接口定义
        System.out.println(urlMatch(interfaceDefinition, url));
        System.out.println(urlMatch(interfaceDefinition, url1));
    }
}
