/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task.mangement.system;
import java.io.*;
import java.util.ArrayList;
/**
 *
 * @author ahmed
 */

public class EmployeeFileManager {

    private static final String FILE_NAME = "E:\\Task-Mangement-System\\employees.dat";

    // LOAD
    public static ArrayList<Employee> loadEmployees() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<Employee>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return null; 
        }
    }


    // SAVE
    public static void saveEmployees(ArrayList<Employee> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ADD NEW EMPLOYEE
    public static void addEmployee(Employee emp) {
        ArrayList<Employee> list = loadEmployees();
        list.add(emp);
        saveEmployees(list);
    }
    
    public static boolean isEmployeeIdExists(String id) {

        ArrayList<Employee> list = loadEmployees();

        for (Employee emp : list) {
            if (emp.getId().equals(id)) {
                return true;
            }
        }
        return false;   
    }

    
    // FIND EMPLOYEE INDEX
    public static int findEmployeeIndexById(String id) {
        ArrayList<Employee> list = loadEmployees();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1; // not found
    }
        // FIND EMPLOYEE
    public static Employee findEmployeeByName(String name) {
        ArrayList<Employee> list = loadEmployees();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equals(name)) {
                return list.get(i);
            }
        }
        return null;
    }
    
    
    public static boolean updateEmployee(
        String id,
        String newName,
        String newAge,
        String newPassword,
        String newPerformance,
        String newWorkHours,
        String newNumberOfTasks,
        Vaction newVaction
    ) {
    ArrayList<Employee> list = loadEmployees();

    for (Employee emp : list) {
        if (emp.getId().equals(id)) {
            emp.setName(newName);
            emp.setAge(newAge);
            emp.setPassword(newPassword);
            emp.setPerformance(newPerformance);
            emp.setWorkHours(newWorkHours);
            emp.setNumberOfTasks(newNumberOfTasks);
            emp.setVaction(newVaction);

            saveEmployees(list);
            return true;
        }
    }

    return false; 
    }

    public static boolean updateVacationOnly(String id, Vaction newVaction) {
    ArrayList<Employee> list = loadEmployees();

    for (Employee emp : list) {
        if (emp.getId().equals(id)) {
            emp.setVaction(newVaction);
            saveEmployees(list);
            return true;
        }
    }
    return false;
    }
    

    // DELETE 
    public static boolean deleteEmployee(String id) {
        ArrayList<Employee> list = loadEmployees();
        int index = findEmployeeIndexById(id);

        if (index == -1) return false;

        list.remove(index);
        saveEmployees(list);
        return true;
    }
     public static ArrayList<String> loadNames() {
        ArrayList<Employee> employees = loadEmployees();
        ArrayList<String> names = new ArrayList<>();

        for (Employee e : employees) {
            names.add(e.getName());
        }

        return names;
    }


    //       Load ONLY IDs
    public static ArrayList<String> loadIDs() {
        ArrayList<Employee> employees = loadEmployees();
        ArrayList<String> ids = new ArrayList<>();

        for (Employee e : employees) {
            ids.add(e.getId());
        }

        return ids;
    }

    //       Load ONLY Password

    public static ArrayList<String> loadPasswords() {
        ArrayList<Employee> employees = loadEmployees();
        ArrayList<String> passwords = new ArrayList<>();

        for (Employee e : employees) {
            passwords.add(e.getPassword());
        }

        return passwords;
    }

    public static Employee loadEmployeeByID(String id) {
        ArrayList<Employee> employees = loadEmployees();

        for (Employee e : employees) {
            if (e.getId().equals(id)) {
                return e;
            }
        }

        return null;
    }

    public static String loadPasswordByID(String id) {
        ArrayList<Employee> employees = loadEmployees();

        for (Employee e : employees) {
            if (e.getId().equals(id)) {  
                return e.getPassword();
            }
        }

        return null;
    }
}
