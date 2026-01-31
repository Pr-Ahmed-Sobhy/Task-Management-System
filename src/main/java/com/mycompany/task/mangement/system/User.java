/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task.mangement.system;

import java.util.ArrayList;

/**
 *
 * @author ahmed
 */
import java.io.Serializable;

public class User extends Person implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String name;
    private String id;
    private String age;
    private String password;
    private int numberOfTasks;
    private String feedback;
    private ArrayList<Task> userTasks = new ArrayList<>();
    
    public User() {}

    public User(String name, String id, String password,String age, int numberOfTasks) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.password = password;
        this.numberOfTasks = numberOfTasks;
    }


    public String getName() { 
        return name; 
    }

    public String getId() {
        return id; 
    }

    public String getAge() {
        return age; 
    }

    public String getPassword() {
        return password; 
    }
    
    public int getNumberOfTasks() {
        return numberOfTasks; 
    }
    
    public ArrayList<Task> getUserTasks(){
        return userTasks;
    }
        
    public String getFeedback(){
        return feedback;
    }
    
    @Override
    public void setName(String name) { 
        this.name = name; 
    }
    @Override
    public void setId(String id) { 
        this.id = id; 
    }
    @Override
    public void setAge(String age) { 
        this.age = age; 
    }
    @Override
    public void setPassword(String password) {
        this.password = password; 
    }
  
    public void setNumberOfTasks(int numberOfTasks) { 
        this.numberOfTasks = numberOfTasks; 
    }
    
    public void setUserTasks(ArrayList<Task> userTasks){
        this.userTasks = userTasks;
    }
    
    public void setFeedback(String feedback){
        this.feedback = feedback;
    }
    
}