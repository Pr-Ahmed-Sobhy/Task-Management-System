/*
 * Click nbfs://nbhost/SystemFileSystem/Tuserlates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Tuserlates/Classes/Class.java to edit this tuserlate
 */
package com.mycompany.task.mangement.system;

/**
 *
 * @author ahmed
 */
import static com.mycompany.task.mangement.system.EmployeeFileManager.loadEmployees;
import static com.mycompany.task.mangement.system.EmployeeFileManager.saveEmployees;
import java.io.*;
import java.util.ArrayList;

public class UserFileManager {

    private static final String FILE_NAME = "E:\\Task-Mangement-System\\User.dat";

    // LOAD
    public static ArrayList<User> loadUsers() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<User>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // SAVE 
    public static void saveUsers(ArrayList<User> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //ADD NEW USER
    public static void addUser(User user) {
        ArrayList<User> list = loadUsers();
        list.add(user);
        saveUsers(list);
    }
    
    public static boolean isUserIdExists(String id) {

        ArrayList<User> list = loadUsers();

        for (User user : list) {
            if (user.getId().equals(id)) {
                return true;
            }
        }
        return false;   
    }

    //FIND USER INDEX
    public static int findUserIndexById(String id) {
        ArrayList<User> list = loadUsers();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1; // not found
    }
        // FIND USER
    public static User findUserByName(String name) {
        ArrayList<User> list = loadUsers();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals(name)) {
                return list.get(i);
            }
        }
        return null;
    }
    
    public static User findUserById(String id) {
        ArrayList<User> list = loadUsers();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                return list.get(i);
            }
        }
        return null;
    }

    //UPDATE USER
    public static boolean updateUser(
            String id,
            String newName,
            String newPassword,
            String newAge,
            int newNumberOfTasks
    ) {

        ArrayList<User> list = loadUsers();
        int index = findUserIndexById(id);

        if (index == -1) return false;

        User user = list.get(index);

        user.setName(newName);
        user.setAge(newAge);
        user.setPassword(newPassword);
        user.setNumberOfTasks(newNumberOfTasks);

        saveUsers(list);
        return true;
    }
    
    public static boolean addTasksOnly(String id,ArrayList<Task> task) {
    ArrayList<User> list = loadUsers();

    for (User user : list) {
        if (user.getId().equals(id)) {
            user.setUserTasks(task);
            saveUsers(list);
            return true;
        }
    }
    return false;
    }
    
    public static boolean addFeedback(String id,String feedback) {
    ArrayList<User> list = loadUsers();

    for (User user : list) {
        if (user.getId().equals(id)) {
            user.setFeedback(feedback);
            saveUsers(list);
            return true;
        }
    }
    return false;
    }
    
    public static boolean addNumberOfTasks(String id,int numberOfTasks) {
    ArrayList<User> list = loadUsers();

    for (User user : list) {
        if (user.getId().equals(id)) {
            user.setNumberOfTasks(numberOfTasks);
            saveUsers(list);
            return true;
        }
    }
    return false;
    }
    
    //DELETE
    public static boolean deleteUser(String id) {
        ArrayList<User> list = loadUsers();
        int index = findUserIndexById(id);

        if (index == -1) return false;

        list.remove(index);
        saveUsers(list);
        return true;
    }

    // Load ONLY NAMES

     public static ArrayList<String> loadNames() {
        ArrayList<User> userList = loadUsers();
        ArrayList<String> names = new ArrayList<>();

        for (User u : userList) {
            names.add(u.getName());
        }

        return names;
    }


    //       Load ONLY IDs

    public static ArrayList<String> loadIDs() {
        ArrayList<User> userList = loadUsers();
        ArrayList<String> ids = new ArrayList<>();

        for (User u : userList) {
            ids.add(u.getId());
        }

        return ids;
    }

    //       Load ONLY Password
    
    public static ArrayList<String> loadPasswords() {
    ArrayList<User> userList = loadUsers();
    ArrayList<String> passwords = new ArrayList<>();

    for (User u : userList) {
        passwords.add(u.getPassword());
    }

    return passwords;
}
public static String loadPasswordByID(String id) {
    ArrayList<User> userList = loadUsers();

    for (User u : userList) {
        if (u.getId().equals(id)) {  
            return u.getPassword();
        }
    }

    return null;
}

}