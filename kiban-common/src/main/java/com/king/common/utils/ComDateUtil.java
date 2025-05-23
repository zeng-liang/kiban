package com.king.common.utils;

import cn.hutool.core.date.DatePattern;
import lombok.Data;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author ZengL
 * @description
 * @since 2024/7/8
 */
public class ComDateUtil {

    public static final String NORM_HOUR_PATTERN = "yyyy-MM-dd HH";
    public static final String NORM_DAY_PATTERN = "yyyy/MM/dd";
    public static final String NORM_MONTH_PATTERN = "yyyy/MM";
    public static final SimpleDateFormat SIMPLE_FULL_DATE = new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN);
    public static final DateTimeFormatter NORM_HOUR_FORMATTER = DateTimeFormatter.ofPattern(NORM_HOUR_PATTERN);
    public static final DateTimeFormatter NORM_DATE_FORMATTER = DatePattern.createFormatter(NORM_DAY_PATTERN);
    public static final DateTimeFormatter NORM_MONTH_FORMATTER = DatePattern.createFormatter(NORM_MONTH_PATTERN);

    @Data
    public static class BetweenDate {
        private LocalDateTime start;
        private LocalDateTime end;
    }

    public static Date parseToDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.of("Asia/Shanghai")).toInstant());
    }

    public static Date parseStringDateFull(String str) {
        try {
            return SIMPLE_FULL_DATE.parse(str);
        } catch (ParseException ignored) {
        }
        return new Date();
    }

    /**
     * 获取两个时间中的标准时间 秒
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 时间列表
     */
    public static List<BetweenDate> getSecondsBetween(LocalDateTime start, LocalDateTime end) {
        List<BetweenDate> betweenDates = new ArrayList<>();
        int between = (int) ChronoUnit.SECONDS.between(start, end) + 1;
        for (int i = 0; i <= between; i++) {
            LocalDateTime localDateTime = start.plusHours(i);
            BetweenDate betweenDate = new BetweenDate();
            betweenDate.setStart(getStartOrEndTime(localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond()));
            betweenDate.setEnd(getStartOrEndTime(localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute(), localDateTime.getSecond()));
            betweenDates.add(betweenDate);
        }
        return betweenDates;
    }

    /**
     * 获取两个时间中的标准时间 分钟
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 时间列表
     */
    public static List<BetweenDate> getMinutesBetween(LocalDateTime start, LocalDateTime end) {
        List<BetweenDate> betweenDates = new ArrayList<>();
        int between = (int) ChronoUnit.MINUTES.between(start, end) + 1;
        for (int i = 0; i <= between; i++) {
            LocalDateTime localDateTime = start.plusHours(i);
            BetweenDate betweenDate = new BetweenDate();
            betweenDate.setStart(getStartOrEndTime(true, localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute()));
            betweenDate.setEnd(getStartOrEndTime(false, localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour(), localDateTime.getMinute()));
            betweenDates.add(betweenDate);
        }
        return betweenDates;
    }

    /**
     * 获取两个时间中的标准时间 小时
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 时间列表
     */
    public static List<BetweenDate> getHoursBetween(LocalDateTime start, LocalDateTime end) {
        List<BetweenDate> betweenDates = new ArrayList<>();
        int between = (int) ChronoUnit.HOURS.between(start, end) + 1;
        for (int i = 0; i <= between; i++) {
            LocalDateTime localDateTime = start.plusHours(i);
            BetweenDate betweenDate = new BetweenDate();
            betweenDate.setStart(getStartOrEndTime(true, localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour()));
            betweenDate.setEnd(getStartOrEndTime(false, localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth(), localDateTime.getHour()));
            betweenDates.add(betweenDate);
        }
        return betweenDates;
    }

    /**
     * 获取两个时间中的标准时间 天
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 时间列表
     */
    public static List<BetweenDate> getDaysBetween(LocalDateTime start, LocalDateTime end) {
        List<BetweenDate> betweenDates = new ArrayList<>();
        int between = (int) ChronoUnit.DAYS.between(start, end) + 1;
        for (int i = 0; i <= between; i++) {
            LocalDateTime localDateTime = start.plusDays(i);
            BetweenDate betweenDate = new BetweenDate();
            betweenDate.setStart(getStartOrEndTime(true, localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth()));
            betweenDate.setEnd(getStartOrEndTime(false, localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth()));
            betweenDates.add(betweenDate);
        }
        return betweenDates;
    }

    /**
     * 获取两个时间中的标准时间 月
     *
     * @param start 开始时间
     * @param end   结束时间
     * @return 时间列表
     */
    public static List<BetweenDate> getMonthsBetween(LocalDateTime start, LocalDateTime end) {
        List<BetweenDate> betweenDates = new ArrayList<>();
        int between = (int) ChronoUnit.MONTHS.between(start, end);
        for (int i = 0; i <= between; i++) {
            LocalDateTime localDateTime = start.plusMonths(i);
            BetweenDate betweenDate = new BetweenDate();
            betweenDate.setStart(getStartOrEndTime(true, localDateTime.getYear(), localDateTime.getMonthValue()));
            betweenDate.setEnd(getStartOrEndTime(false, localDateTime.getYear(), localDateTime.getMonthValue()));
            betweenDates.add(betweenDate);
        }
        return betweenDates;
    }

    /**
     * 获取开始或结束时间
     *
     * @param isStart 类型 1开始 2结束
     * @return 时间
     */
    public static LocalDateTime getStartOrEndTime(boolean isStart) {
        int year = LocalDateTime.now().getYear();
        return getStartOrEndTime(isStart, year);
    }

    /**
     * 获取开始或结束时间
     *
     * @param isStart 类型 1开始 2结束
     * @param year    年份
     * @return 时间
     */
    public static LocalDateTime getStartOrEndTime(boolean isStart, int year) {
        int month;
        if (isStart) {
            month = 1;
        } else {
            month = 12;
        }
        return getStartOrEndTime(isStart, year, month);
    }

    /**
     * 获取开始或结束时间
     *
     * @param isStart 类型 1开始 2结束
     * @param year    年份
     * @param month   月
     * @return 时间
     */
    public static LocalDateTime getStartOrEndTime(boolean isStart, int year, int month) {
        int day;
        if (isStart) {
            day = 1;
        } else {
            LocalDateTime lastDayOfMonth = YearMonth.of(year, month).atEndOfMonth().atTime(LocalDateTime.MAX.toLocalTime());
            day = lastDayOfMonth.getDayOfMonth();
        }
        return getStartOrEndTime(isStart, year, month, day);
    }

    /**
     * 获取开始或结束时间
     *
     * @param isStart 类型 1开始 2结束
     * @param year    年份
     * @param month   月
     * @param day     日
     * @return 时间
     */
    public static LocalDateTime getStartOrEndTime(boolean isStart, int year, int month, int day) {
        int hour;
        if (isStart) {
            hour = 0;
        } else {
            hour = 23;
        }
        return getStartOrEndTime(isStart, year, month, day, hour);
    }

    /**
     * 获取开始或结束时间
     *
     * @param isStart 类型 1开始 2结束
     * @param year    年份
     * @param month   月
     * @param day     日
     * @param hour    小时
     * @return 时间
     */
    public static LocalDateTime getStartOrEndTime(boolean isStart, int year, int month, int day, int hour) {
        int minute;
        if (isStart) {
            minute = 0;
        } else {
            minute = 59;
        }
        return getStartOrEndTime(isStart, year, month, day, hour, minute);
    }

    /**
     * 获取开始或结束时间
     *
     * @param isStart 类型 1开始 2结束
     * @param year    年份
     * @param month   月
     * @param day     日
     * @param hour    小时
     * @param minute  分钟
     * @return 时间
     */
    public static LocalDateTime getStartOrEndTime(boolean isStart, int year, int month, int day, int hour, int minute) {
        int second;
        if (isStart) {
            second = 0;
        } else {
            second = 59;
        }
        return getStartOrEndTime(year, month, day, hour, minute, second);
    }

    /**
     * 获取开始或结束时间
     *
     * @param year   年份
     * @param month  月
     * @param day    日
     * @param hour   小时
     * @param minute 分钟
     * @param second 秒
     * @return 时间
     */
    public static LocalDateTime getStartOrEndTime(int year, int month, int day, int hour, int minute, int second) {
        return LocalDateTime.of(year, month, day, hour, minute, second);
    }


}
