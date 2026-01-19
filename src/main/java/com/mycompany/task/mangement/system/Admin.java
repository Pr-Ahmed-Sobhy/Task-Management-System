/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task.mangement.system;

import java.io.Serializable;

/**
 *
 * @author ahmed
 */



public class Admin extends Person implements Serializable{
    
    private static final long serialVersionUID = 1L;
    private String name = AdminstrationFileManager.loadAdminName();
    private String id = AdminstrationFileManager.loadAdminId();
    private String password = AdminstrationFileManager.loadAdminPassword();
    
    public Admin(){
    }
    public Admin(String name, String id, String password){
        this.name=name;
        this.id=id;
        this.password=password;
    }
    @Override
    public String getId(){
        return id;
    }
    @Override
    public String getPassword(){
        return password;
    }
    @Override
    public String getName(){
        return name;
    }

    @Override
    public String getAge() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void setName(String name) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void setId(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void setPassword(String password) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void setAge(String age) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
