package com.basics;
import java.util.Scanner;
public class EvenOddWithoutModulus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number:");
        int n= sc.nextInt();
        if((n&1)==0) {
            System.out.println(n+ "even");

        }else {
            System.out.println(n+ "odd");
        }
    }
}
