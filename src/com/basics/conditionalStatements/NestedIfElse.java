package com.basics.conditionalStatements;
import java.util.Scanner;
public class NestedIfElse {
    public static void main(String[] args) {
        // Nesting - Condition Inside Condition
        /*
        Even -> Weather it is divisable by 4 or not
        odd -> Wheather it id divisable by 3 or not
         */
        // object -> ClassName obj = new Classname();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number:");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            if (n % 4 == 0) {
                System.out.println(n + " is div by 4");
            } else {
                if (n % 3 == 0) {
                    System.out.println(n + " is div by 3");
                } else {
                    System.out.println(n + "is not & not div by 3");
                }


            }

        }
    }
}