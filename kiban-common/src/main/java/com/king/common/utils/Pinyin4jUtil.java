package com.king.common.utils;

import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import org.apache.commons.lang3.StringUtils;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * 拼音转换工具类
 *
 * @author ZengL
 */
public class Pinyin4jUtil {

    /**
     * Default Format 默认输出格式
     *
     * @return 默认格式
     */
    public static HanyuPinyinOutputFormat getDefaultOutputFormat() {
        HanyuPinyinOutputFormat format = new HanyuPinyinOutputFormat();
        format.setCaseType(HanyuPinyinCaseType.LOWERCASE);// 小写
        format.setToneType(HanyuPinyinToneType.WITHOUT_TONE);// 没有音调数字
        format.setVCharType(HanyuPinyinVCharType.WITH_U_AND_COLON);// u显示
        return format;
    }

    /**
     * 获取中文汉字拼音 默认输出
     *
     * @param chinese 汉字
     * @return 汉字拼音
     */
    public static String getPinyin(String chinese) {
        return getPinyinZh_CN(makeStringByStringSet(chinese));
    }

    /**
     * 拼音大写输出
     *
     * @param chinese 汉字
     * @return 拼音大写
     */
    public static String getPinyinToUpperCase(String chinese) {
        return getPinyinZh_CN(makeStringByStringSet(chinese)).toUpperCase();
    }

    /**
     * 拼音小写输出
     *
     * @param chinese 汉字
     * @return 拼音小写
     */
    public static String getPinyinToLowerCase(String chinese) {
        return getPinyinZh_CN(makeStringByStringSet(chinese)).toLowerCase();
    }

    /**
     * 首字母大写输出
     *
     * @param chinese 汉字
     * @return 首字母大写
     */
    public static String getPinyinFirstToUpperCase(String chinese) {
        return getPinyin(chinese);
    }

    /**
     * 拼音简拼输出
     *
     * @param chinese 汉字
     * @return 拼音简拼
     */
    public static String getPinyinJianPin(String chinese) {
        return getPinyinJP(getPinyin(chinese));
    }

    /**
     * 字符集转换
     *
     * @param chinese 中文汉字
     */
    public static Set<String> makeStringByStringSet(String chinese) {
        if (StringUtils.isBlank(chinese)) {
            return new HashSet<>();
        }
        char[] chars = chinese.toCharArray();
        if (!"".equalsIgnoreCase(chinese.trim())) {
            char[] srcChar = chinese.toCharArray();
            String[][] temp = new String[chinese.length()][];
            for (int i = 0; i < srcChar.length; i++) {
                char c = srcChar[i];

                // 是中文或者a-z或者A-Z转换拼音  
                if (String.valueOf(c).matches("[\\u4E00-\\u9FA5]+")) {

                    try {
                        temp[i] = PinyinHelper.toHanyuPinyinStringArray(
                                chars[i], getDefaultOutputFormat());

                    } catch (BadHanyuPinyinOutputFormatCombination e) {
                        e.printStackTrace();
                    }
                } else {
                    temp[i] = new String[]{String.valueOf(srcChar[i])};
                }
            }
            String[] pingYinArray = exchange(temp);
            Set<String> zhongWenPinYin = new HashSet<>();
            Collections.addAll(zhongWenPinYin, pingYinArray);
            return zhongWenPinYin;
        }
        return new HashSet<>();
    }


    /**
     * @param strJaggedArray strJaggedArray
     * @return 数组
     */
    public static String[] exchange(String[][] strJaggedArray) {
        String[][] temp = doExchange(strJaggedArray);
        return temp[0];
    }

    /**
     * @param strJaggedArray strJaggedArray
     * @return 数组
     */
    private static String[][] doExchange(String[][] strJaggedArray) {
        int len = strJaggedArray.length;
        if (len >= 2) {
            int len1 = strJaggedArray[0].length;
            int len2 = strJaggedArray[1].length;
            int newLen = len1 * len2;
            String[] temp = new String[newLen];
            int index = 0;
            for (int i = 0; i < len1; i++) {
                for (int j = 0; j < len2; j++) {
                    temp[index] = capitalize(strJaggedArray[0][i])
                            + capitalize(strJaggedArray[1][j]);
                    index++;
                }
            }
            String[][] newArray = new String[len - 1][];
            System.arraycopy(strJaggedArray, 2, newArray, 1, len - 2);
            newArray[0] = temp;
            return doExchange(newArray);
        } else {
            return strJaggedArray;
        }
    }

    /**
     * 首字母大写
     *
     * @param s 拼音
     * @return 大写
     */
    public static String capitalize(String s) {
        if (StringUtils.isNotBlank(s)) {
            char[] ch;
            ch = s.toCharArray();
            if (ch[0] >= 'a' && ch[0] <= 'z') {
                ch[0] = (char) (ch[0] - 32);
            }
            return new String(ch);
        }
        return s;
    }

    /**
     * 字符串集合转换字符串(逗号分隔)
     *
     * @param stringSet 符串集合
     * @return 字符串集合转换字符串(逗号分隔)
     */
    public static String getPinyinZh_CN(Set<String> stringSet) {
        StringBuilder str = new StringBuilder();
        int i = 0;
        for (String s : stringSet) {
            if (i == stringSet.size() - 1) {
                str.append(s);
            } else {
                str.append(s).append(",");
            }
            i++;
        }
        return str.toString();
    }

    /**
     * 获取每个拼音的简称
     *
     * @param chinese 汉字
     * @return 每个拼音的简称
     */
    public static String getPinyinJP(String chinese) {
        String[] strArray = chinese.split(",");
        StringBuilder strChar = new StringBuilder();
        for (String str : strArray) {
            // 将字符串转化成char型数组
            char[] arr = str.toCharArray();
            for (char c : arr) {
                // 判断是否是非小写字母
                if (!(c >= 97 && c <= 122)) {
                    strChar.append(c);
                }
            }
        }
        return strChar.toString();
    }

    public static void main(String[] args) {
        String str = "诸葛孔明";
        System.out.println("拼音输出：" + getPinyin(str));
        System.out.println("小写输出：" + getPinyinToLowerCase(str));
        System.out.println("大写输出：" + getPinyinToUpperCase(str));
        System.out.println("首字母大写输出：" + getPinyinFirstToUpperCase(str));
        System.out.println("简拼输出：" + getPinyinJianPin(str));

    }
}  