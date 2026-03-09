package org.quen.qnrandomspawns.util;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * 时间工具类
 * 提供各种时间格式化和转换功能
 */
public class TimeUtils {

    // 预定义的格式化器（线程安全）
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMATTING = DateTimeFormatter.ofPattern("yyyy:MM:dd");

    /**
     * 获取当前时间的格式化字符串 (HH:mm:ss)
     *
     * @return 格式化的时间字符串，如 "14:35:12"
     */
    public static String getCurrentTime() {
        return formatTime(System.currentTimeMillis());
    }

    /**
     * 获取添加后时间的格式化字符串 (HH:mm:ss)
     * 加上 1 分钟的毫秒数（60 秒 * 1000 毫秒）
     *
     * @return 格式化的时间字符串，如 "14:35:12"
     */
    public static String getAddCurrentTime(long addPerSecondTime) {
        return formatTime(System.currentTimeMillis() + (addPerSecondTime * 1000));
    }

    /**
     * 获取当前到达添加时间还有多少秒 (HH:mm:ss)
     * 计算从当前时间到指定格式时间还有多少秒
     *
     * @param formattingTime 目标时间字符串，格式为 "HH:mm:ss"，如 "14:35:12"
     * @return 剩余秒数字符串，如 "10"
     */
    public static String getCurrentArriveAddTime(String formattingTime) {
        try {
            // 解析目标时间
            LocalTime targetTime = LocalTime.parse(formattingTime, TIME_FORMATTER);

            // 获取当前时间
            LocalTime currentTime = LocalTime.now();

            // 计算时间差
            Duration duration;
            if (targetTime.isAfter(currentTime)) {
                // 目标时间在今天
                duration = Duration.between(currentTime, targetTime);
            } else {
                // 目标时间在明天（如果已经过了今天的目标时间）
                duration = Duration.between(currentTime, targetTime.plusHours(24));
            }

            // 返回秒数
            return String.valueOf(duration.getSeconds());
        } catch (Exception e) {
            // 如果解析失败，返回错误信息或默认值
            return "0";
        }
    }

    /**
     * 获取当前到达添加时间还有多少秒 (重载方法，返回long类型)
     *
     * @param formattingTime 目标时间字符串，格式为 "HH:mm:ss"，如 "14:35:12"
     * @return 剩余秒数
     */
    public static long getCurrentArriveAddTimeLong(String formattingTime) {
        try {
            LocalTime targetTime = LocalTime.parse(formattingTime, TIME_FORMATTER);
            LocalTime currentTime = LocalTime.now();

            Duration duration;
            if (targetTime.isAfter(currentTime)) {
                duration = Duration.between(currentTime, targetTime);
            } else {
                duration = Duration.between(currentTime, targetTime.plusHours(24));
            }

            return duration.getSeconds();
        } catch (Exception e) {
            return 0L;
        }
    }

    /**
     * 获取从当前时间到目标时间的倒计时（支持10->1的显示方式）
     *
     * @param formattingTime 目标时间 "HH:mm:ss"
     * @param totalSeconds   总倒计时秒数（例如10秒）
     * @return 当前应该显示的秒数（10,9,8...1）
     */
    public static long getCountdownDisplay(String formattingTime, int totalSeconds) {
        // 获取剩余总秒数
        long remainingSeconds = getCurrentArriveAddTimeLong(formattingTime);

        // 计算已经过去的秒数
        long elapsedSeconds = totalSeconds - remainingSeconds;

        // 返回当前应该显示的数字（从totalSeconds递减到1）
        if (elapsedSeconds < 0) {
            return totalSeconds; // 还没开始，显示最大值
        } else if (elapsedSeconds >= totalSeconds) {
            return 0; // 倒计时结束
        } else {
            return totalSeconds - elapsedSeconds; // 递减显示
        }
    }

    /**
     * 获取当前日期 (重载方法，返回String类型)
     * 格式为 "yyyy:MM:dd"，如 "2025:01:01"
     *
     * @return 剩余秒数
     */
    public static String getDATE() {
        return LocalDate.now().format(DATE_FORMATTING);
    }

    /**
     * 将时间戳格式化为时间字符串 (HH:mm:ss)
     *
     * @param timestamp 时间戳（毫秒）
     * @return 格式化的时间字符串
     */
    public static String formatTime(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        return sdf.format(new Date(timestamp));
    }

    /**
     * 获取今天是周几 (Java 8+推荐)
     * 返回1-7，1表示周一，7表示周日
     *
     * @return 周几的数字
     */
    public static int getDayOfWeek() {
        return java.time.LocalDate.now().getDayOfWeek().getValue();
        // DayOfWeek.MONDAY.getValue() = 1
        // DayOfWeek.SUNDAY.getValue() = 7
    }

    /**
     * 判断当前时间是否达到刷新条件
     *
     * @param current 当前时间，格式：yyyy:MM:dd|HH:mm:ss
     * @param refresh 刷新时间，格式：yyyy:MM:dd|HH:mm:ss
     * @return true-可刷新（当前时间≥刷新时间），false-不可刷新
     * @note 基于字符串字典序比较，要求时间格式严格一致且数字补零到2位
     */
    public static boolean judgeTheTime(String current, String refresh) {
        try {
            return current.compareTo(refresh) >= 0;
        } catch (NullPointerException e) {
            return false;
        }
    }
}