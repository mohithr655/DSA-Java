package com.basics.oops.pillers.Encapsulation;

public class EncapDemo {
    public static void main(String[] args){
        Employee e1= new Employee();
        e1.setId(101);
        e1.setEmail("rx100@gmail.com");
        System.out.println(e1.getId());
        System.out.println(e1.getEmail());
    }

}
