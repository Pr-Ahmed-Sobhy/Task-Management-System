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
public class Vaction implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String from;
    private String to;
    private String type;
    private String info;
    private boolean vactionRequest;
    private int submit = 0;
    
    public Vaction() {
        
    }
    public Vaction(String from, String to, String type , String info ,boolean vactionRequest) {
        this.from = from;
        this.to = to;
        this.type = type;
        this.info = info;
        this.vactionRequest = vactionRequest; 
    }
    
    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }
        
    public String getType() {
        return type;
    }
    
    public String getInfo() {
        return info;
    }
    
    public boolean getVactionRequest() {
        return vactionRequest;
    }
    
    public int getSubmit() {
        return submit;
    }
    
    public void setVactionRequest(boolean vactionRequest) {
        this.vactionRequest = vactionRequest;
    }
    
    public void setSubmit(int submit) {
        this.submit = submit;
    }
}