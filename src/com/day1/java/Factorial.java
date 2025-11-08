package com.day1.java;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        System.out.println("enter M value:");
        int m = scanner.nextInt();
        int fact =1;

            for (int i= 1;i<=m; i++){

                fact*=i;

            }
        System.out.println("factorial of a num:"+fact);
    }
}