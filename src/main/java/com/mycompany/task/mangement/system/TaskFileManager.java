/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task.mangement.system;

/**
 *
 * @author ahmed
 */

import static com.mycompany.task.mangement.system.UserFileManager.loadUsers;
import java.io.*;
import java.time.*;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;


public class TaskFileManager {

    private static final String FILE_NAME = "E:\\Task-Mangement-System\\Task.dat";

    // LOAD TASK (Spicy)
    public static ArrayList<Task> loadTasks() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<Task>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    //SAVE TASK (Spicy)
    public static void saveTask(ArrayList<Task> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ADD NEW TASK (Spicy)
    public static void addTask(Task task) {
        ArrayList<Task> list = loadTasks();
        list.add(task);
        saveTask(list);
    }

    public static boolean isTaskTitleExists(String title) {
        ArrayList<Task> list = loadTasks();

        for (Task task : list) {
            if (task.getTitle().equals(title)) {
                return true;
            }
        }
        return false;   
    }
        
    // FIND TASK (Spicy)
    public static int findTaskIndexByTitle(String title) {
        ArrayList<Task> list = loadTasks();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getTitle().equals(title)) {
                return i;
            }
        }
        return -1; // not found
    }
        //  FIND TASK (Spicy)
   public static Task findTaskByTitle(String title) {
        ArrayList<Task> list = loadTasks();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getTitle().equals(title)) {
                return list.get(i);
            }
        }
        return null;
    }

    //   UPDATE TASK (Spicy)
   public static boolean updateTask(
        String title,
        String newDescreption,
        String newAssignedEmployee,
        String newStatus,
        String newCreatorName,
        LocalDate newDeadline 
    ) {
        ArrayList<Task> list = loadTasks(); 
        int index = findTaskIndexByTitle(title);  

        if (index == -1) return false;

        Task task = list.get(index);

        task.setDescreption(newDescreption);
        task.setAssignedEmployee(newAssignedEmployee);
        task.setStatus(newStatus);
        task.setCreatorName(newCreatorName);
        task.setDeadline(newDeadline);

        saveTask(list); 
        return true;
    }

   public static boolean updateTaskFromAdmin(
        String title,
        String newDescreption,
        String newAssignedEmployee,
        String newStatus,
        String newPriority
    ) {
        ArrayList<Task> list = loadTasks(); 
        int index = findTaskIndexByTitle(title);  

        if (index == -1) return false;

        Task task = list.get(index);

        task.setDescreption(newDescreption);
        task.setAssignedEmployee(newAssignedEmployee);
        task.setStatus(newStatus);
        task.setPriority(newPriority);

        saveTask(list); 
        return true;
    }

   public static boolean updateTaskFromEmployee(
        String title,
        String newDescreption,
        String newAssignedEmployee,
        String newStatus
    ) {
        ArrayList<Task> list = loadTasks(); 
        int index = findTaskIndexByTitle(title);  

        if (index == -1) return false;

        Task task = list.get(index);

        task.setDescreption(newDescreption);
        task.setAssignedEmployee(newAssignedEmployee);
        task.setStatus(newStatus);

        saveTask(list); 
        return true;
    }
   
    // DELETETASK (Spicy)
    public static boolean deleteTask(String title) {
        ArrayList<Task> list = loadTasks();
        int index = findTaskIndexByTitle(title);

        if (index == -1) return false;

        list.remove(index);
        saveTask(list);
        return true;
    }
    
     public static ArrayList<String> loadTitles() {
        ArrayList<Task> taskList = loadTasks();
        ArrayList<String> titles = new ArrayList<>();

        for (Task t : taskList) {
            titles.add(t.getTitle());
        }

        return titles;
    }
     
}


