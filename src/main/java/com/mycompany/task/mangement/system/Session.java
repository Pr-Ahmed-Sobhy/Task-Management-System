/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task.mangement.system;

/**
 *
 * @author ahmed
 */

public final class Session {

    private static String currentEmployeeId;
    private static String currentUserId;
    private static String taskTitle;
    private Session() {}

    public static void setCurrentEmployeeId(String employeeId) {
        currentEmployeeId = employeeId;
    }

    public static String getCurrentEmployeeId() {
        return currentEmployeeId;
    }

    public static void setCurrentUserId(String userId) {
        currentUserId = userId;
    }

    public static String getCurrentUserId() {
        return currentUserId;
    }

    public static void setCurrentTask(String title) {
        taskTitle = title;
    }

    public static String getCurrentTask() {
        return taskTitle;
    }
    
    public static void clear() {
        currentEmployeeId = null;
        currentUserId = null;
    }
}

