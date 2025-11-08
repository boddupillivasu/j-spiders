package com.day1.java;

public class SwapThreeVariables {

    public static void main(String[] args) {


        int a =10;
        int b =20;
        int c=30;

        System.out.println("before swapping a value:"+a);
        System.out.println("before swapping b value:"+b);
        System.out.println("before swapping c value:"+c);


        a =a+c-b;
        b = a+c-b;
        c = b-a;



        System.out.println("before swapping a value:"+a);
        System.out.println("before swapping b value:"+b);
        System.out.println("before swapping c value:"+c);





    }
}
