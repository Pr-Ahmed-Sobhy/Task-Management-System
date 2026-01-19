package com.mycompany.task.mangement.system;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class AttendanceUtils {


    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");


    private static final Pattern WORK_HOURS_PATTERN =
            Pattern.compile("(\\d+)\\s*hours?\\s*(\\d+)\\s*minutes?", Pattern.CASE_INSENSITIVE);

    private AttendanceUtils() {
   
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return DATE_TIME_FORMATTER.format(dateTime);
    }

    public static Duration calculateWorkedDuration(LocalDateTime checkIn, LocalDateTime checkOut) {
        if (checkIn == null || checkOut == null) {
            return Duration.ZERO;
        }

        Duration d = Duration.between(checkIn, checkOut);
        if (d.isNegative()) {
            return Duration.ZERO;
        }
        return d;
    }

    public static String formatWorkedDuration(Duration duration) {
        if (duration == null || duration.isNegative() || duration.isZero()) {
            return "0 hours 0 minutes";
        }

        long totalMinutes = duration.toMinutes();
        long hours = totalMinutes / 60;
        long minutes = totalMinutes % 60;
        return hours + " hours " + minutes + " minutes";
    }

    public static long parseWorkHoursToMinutes(String text) {
        if (text == null) {
            return 0L;
        }
        String s = text.trim();
        if (s.isEmpty()) {
            return 0L;
        }

        Matcher m = WORK_HOURS_PATTERN.matcher(s);
        if (!m.find()) {
            return 0L;
        }

        try {
            long hours = Long.parseLong(m.group(1));
            long minutes = Long.parseLong(m.group(2));
            if (hours < 0 || minutes < 0) {
                return 0L;
            }
            return hours * 60L + minutes;
        } catch (Exception ex) {
            return 0L;
        }
    }

    public static String formatTotalMinutes(long totalMinutes) {
        if (totalMinutes <= 0) {
            return "0 hours 0 minutes";
        }
        long hours = totalMinutes / 60L;
        long minutes = totalMinutes % 60L;
        return hours + " hours " + minutes + " minutes";
    }

    public static String addWorkedToExisting(String existingSavedText, Duration workedDuration) {
        long existing = parseWorkHoursToMinutes(existingSavedText);
        long add = (workedDuration == null || workedDuration.isNegative()) ? 0L : workedDuration.toMinutes();
        long total = Math.max(0L, existing + add);
        return formatTotalMinutes(total);
    }
}
