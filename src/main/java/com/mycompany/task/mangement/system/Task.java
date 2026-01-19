/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task.mangement.system;

import java.io.Serializable;
import java.time.*;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author ahmed
 */
public class Task implements Serializable{

    private static final long serialVersionUID = 1L;
    
    private String title ;
    private String descreption ;
    private String priority ;
    private String status ;
    
    Employee employee = new Employee();
    private String assignedEmployee = employee.getName();
    
    User user = new User();
    private String creatorName = user.getName();
    
    LocalDate deadline;  
    
    public Task(){
    }
    public Task(String title, String descreption, String assignedEmployee, String status, String creatorName, LocalDate deadline){
        this.title = title;
        this.descreption = descreption;
        this.assignedEmployee = assignedEmployee;
        this.status = status;
        this.creatorName = creatorName;
        this.deadline = deadline;
    }
    public void setAssignedEmployee(String assignedEmployee) {
        this.assignedEmployee = assignedEmployee;
    }
    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }
    public void setDescreption(String descreption) {
        this.descreption = descreption;
    }
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setPriority(String priority){
        this.priority = priority;
    }
    public String getAssignedEmployee() {
        return assignedEmployee;
    }
    public String getCreatorName() {
        return creatorName;
    }
    public String getDescreption() {
        return descreption;
    }
    public LocalDate getDeadline() {
        return deadline;
    }
    public String getStatus() {
        return status;
    }
    public String getTitle() {
        return title;
    }
    public String getPriority(){
        return priority;
    }
    @Override
    public String toString() {
        return title;
    }

}
