package com.basics.loopingStatments;
import java.util.Scanner;
public class PrintEvenOddInRange {
    public static void main(String[] args) {
        System.out.println("Enter the range:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n>0){
            if(n % 2 == 0){
                System.out.println(n+" is EVEN");
            }else {
                System.out.println(n +"is ODD");
            }
            n--;
        }
    }
}
