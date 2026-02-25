package com.basics.oops.pillers.Encapsulation;

public class Employee {
    private int id;
    private String email;

    //setters
    public void setId(int id){
        this.id = id;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getId(){
        return id;
    }
    public String getEmail() {
        return email;
    }

}
