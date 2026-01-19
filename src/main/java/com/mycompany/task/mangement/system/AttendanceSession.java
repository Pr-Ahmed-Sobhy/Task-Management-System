package com.mycompany.task.mangement.system;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public final class AttendanceSession {

    private static final Map<String, LocalDateTime> CHECK_INS = new ConcurrentHashMap<>();

    private AttendanceSession() {
    }

    public static void setCheckIn(String employeeId, LocalDateTime time) {
        if (employeeId == null) return;
        CHECK_INS.put(employeeId, time);
    }

    public static LocalDateTime getCheckIn(String employeeId) {
        if (employeeId == null) return null;
        return CHECK_INS.get(employeeId);
    }

    public static boolean isCheckedIn(String employeeId) {
        if (employeeId == null) return false;
        return CHECK_INS.containsKey(employeeId);
    }

    public static void clearCheckIn(String employeeId) {
        if (employeeId == null) return;
        CHECK_INS.remove(employeeId);
    }
}

