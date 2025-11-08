package com.day1.java;

public class SwappingVariablesUsingTemp {
    public static void main(String[] args) {


        int a  =10;
        int b=34;

        System.out.println("before swapping a value:"+a);
        System.out.println("before swapping b value:"+b);
        int temp =a;
        a =b;
        b = temp;
        System.out.println("after swapping a value:"+a);
        System.out.println("after swapping b value:"+b);
    }
}
