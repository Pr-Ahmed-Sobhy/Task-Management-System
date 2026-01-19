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
public abstract class Person implements Serializable{
    protected String name;
    protected String id;
    protected String password;
    protected String age;

    public Person(String name , String id , String password , String age) {
        this.age = age;
        this.id = id;
        this.name = name;
        this.password = password;
    }
    
    public Person(String name , String id , String password ) {
        this.id = id;
        this.name = name;
        this.password = password;
    }
    
    public Person() {
    }
    
    public abstract String getName();
    public abstract String getAge();
    public abstract String getPassword();
    public abstract String getId();
    
    public abstract void setName(String name);
    public abstract void setId(String id);
    public abstract void setPassword(String password);
    public abstract void setAge(String age);
    
    
}
