/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.task.mangement.system;

import java.io.Serializable;
import java.util.ArrayList;

public class Employee extends Person implements Serializable{

    private static final long serialVersionUID = 1L;
    
    private String name;
    private String id;
    private String age;
    private String password;
    private String performance;
    private String workHours;
    private String numberOfTasks;
    private Vaction vaction ;
    
    public Employee() {}
   
    public Employee(String name, String id, String age, String password,
                    String performance, String workHours, String numberOfTasks) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.password = password;
        this.performance = performance;
        this.workHours = workHours;
        this.numberOfTasks = numberOfTasks;
    }

    @Override
    public String getName() {
        return name; 
    }
    @Override
    public String getId() {
        return id; 
    }
    @Override
    public String getAge() {
        return age; 
    }
    @Override
    public String getPassword() {
        return password; 
    }
    public String getPerformance() {
        return performance; 
    }
    public String getWorkHours() {
        return workHours; 
    }
    public String getNumberOfTasks() {
        return numberOfTasks; 
    }
    public Vaction getVaction() {
        return vaction;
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
    
    public void setPerformance(String performance) { 
        this.performance = performance; 
    }
    
    public void setWorkHours(String workHours) { 
        this.workHours = workHours; 
    }
    
    public void setNumberOfTasks(String numberOfTasks) { 
        this.numberOfTasks = numberOfTasks; 
    }
    
    public void setVaction(Vaction vaction) {
        this.vaction = vaction;
    }
    
}
