package com.basics.loopingStatments;

public class WhileLoop {
    public static void main(String[] args) {
        int a = 10;
        {
            System.out.print(a + " ");
            a++;
        }while (a < 20);
    }
}
