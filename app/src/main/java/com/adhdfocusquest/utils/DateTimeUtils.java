package com.adhdfocusquest.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DateTimeUtils {

    private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm", Locale.getDefault());
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    private static final SimpleDateFormat DATETIME_FORMAT = new SimpleDateFormat("dd/MM/yyyy HH:mm",
            Locale.getDefault());
    private static final SimpleDateFormat DAY_OF_WEEK_FORMAT = new SimpleDateFormat("EEEE", new Locale("vi", "VN"));

    /**
     * Get start of day (00:00:00) timestamp
     */
    public static long getStartOfDay() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }

    /**
     * Get start of day for specific timestamp
     */
    public static long getStartOfDay(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }

    /**
     * Get end of day (23:59:59.999) timestamp
     */
    public static long getEndOfDay() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTimeInMillis();
    }

    /**
     * Get end of day for specific timestamp
     */
    public static long getEndOfDay(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTimeInMillis();
    }

    /**
     * Check if two timestamps are on the same day
     */
    public static boolean isSameDay(long timestamp1, long timestamp2) {
        Calendar cal1 = Calendar.getInstance();
        Calendar cal2 = Calendar.getInstance();
        cal1.setTimeInMillis(timestamp1);
        cal2.setTimeInMillis(timestamp2);

        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
    }

    /**
     * Check if two timestamps are consecutive days
     */
    public static boolean isConsecutiveDay(long previousDay, long currentDay) {
        long dayDiff = (currentDay - previousDay) / Constants.MILLIS_PER_DAY;
        return dayDiff == 1;
    }

    /**
     * Format timestamp to time string (HH:mm)
     */
    public static String formatTime(long timestamp) {
        return TIME_FORMAT.format(new Date(timestamp));
    }

    /**
     * Format timestamp to date string (dd/MM/yyyy)
     */
    public static String formatDate(long timestamp) {
        return DATE_FORMAT.format(new Date(timestamp));
    }

    /**
     * Format timestamp to datetime string (dd/MM/yyyy HH:mm)
     */
    public static String formatDateTime(long timestamp) {
        return DATETIME_FORMAT.format(new Date(timestamp));
    }

    /**
     * Get day of week (Vietnamese)
     */
    public static String getDayOfWeek(long timestamp) {
        return DAY_OF_WEEK_FORMAT.format(new Date(timestamp));
    }

    /**
     * Calculate time difference in minutes
     */
    public static long getMinutesDifference(long timestamp1, long timestamp2) {
        return (timestamp2 - timestamp1) / Constants.MILLIS_PER_MINUTE;
    }

    /**
     * Calculate time difference in hours
     */
    public static long getHoursDifference(long timestamp1, long timestamp2) {
        return (timestamp2 - timestamp1) / Constants.MILLIS_PER_HOUR;
    }

    /**
     * Calculate time difference in days
     */
    public static long getDaysDifference(long timestamp1, long timestamp2) {
        return (timestamp2 - timestamp1) / Constants.MILLIS_PER_DAY;
    }

    /**
     * Check if timestamp is in the past
     */
    public static boolean isPast(long timestamp) {
        return timestamp < System.currentTimeMillis();
    }

    /**
     * Check if timestamp is in the future
     */
    public static boolean isFuture(long timestamp) {
        return timestamp > System.currentTimeMillis();
    }

    /**
     * Check if timestamp is today
     */
    public static boolean isToday(long timestamp) {
        return isSameDay(timestamp, System.currentTimeMillis());
    }

    /**
     * Get time until start (for display)
     * Returns: "Còn 15 phút", "Còn 2 giờ", "Đã quá hạn"
     */
    public static String getTimeUntilStart(long startTime) {
        long now = System.currentTimeMillis();
        long diff = startTime - now;

        if (diff < 0) {
            return "Đã quá hạn";
        }

        long minutes = diff / Constants.MILLIS_PER_MINUTE;
        if (minutes < 60) {
            return "Còn " + minutes + " phút";
        }

        long hours = diff / Constants.MILLIS_PER_HOUR;
        if (hours < 24) {
            return "Còn " + hours + " giờ";
        }

        long days = diff / Constants.MILLIS_PER_DAY;
        return "Còn " + days + " ngày";
    }

    /**
     * Get start of day for specific timestamp (alias for clarity)
     */
    public static long getStartOfDayForTimestamp(long timestamp) {
        return getStartOfDay(timestamp);
    }

    /**
     * Get end of day for specific timestamp (alias for clarity)
     */
    public static long getEndOfDayForTimestamp(long timestamp) {
        return getEndOfDay(timestamp);
    }

    /**
     * Get yesterday's start of day timestamp
     */
    public static long getYesterdayStart() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }

    /**
     * Private constructor to prevent instantiation
     */
    private DateTimeUtils() {
        throw new AssertionError("Cannot instantiate DateTimeUtils class");
    }
}
