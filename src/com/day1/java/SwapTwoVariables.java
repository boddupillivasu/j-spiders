package com.day1.java;

public class SwapTwoVariables {
    public static void main(String[] args) {

        // before swapping
        int a =10;
        int  b =12;
        System.out.println("before swapping a value:"+a);
        System.out.println("before swapping b value:"+b);

        a = a+b;
        b =a-b;
        a =a-b;

        System.out.println("after swapping a value:"+a);
        System.out.println("after swapping b value:"+b);


    }
}
