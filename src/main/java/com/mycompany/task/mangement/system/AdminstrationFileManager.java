/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task.mangement.system;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import static java.lang.constant.ConstantDescs.NULL;
import java.util.ArrayList;

/**
 *
 * @author ahmed
 */
public class AdminstrationFileManager {

    private static final String FILE_NAME = "E:\\Task-Mangement-System\\Admin.dat";

    public static void saveAdmin(Admin admin) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(admin);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Admin loadAdmin() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new Admin();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Admin) ois.readObject();
        } catch (Exception e) {
            return new Admin();
        }
    }
    
    public static String loadAdminName() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return "";

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Admin admin = (Admin) ois.readObject();   
            return admin.getName();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    
    public static String loadAdminId() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return "";

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Admin admin = (Admin) ois.readObject();  
            return admin.getId();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    
    public static String loadAdminPassword() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return "";

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Admin admin = (Admin) ois.readObject();  
            return admin.getPassword();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
    


