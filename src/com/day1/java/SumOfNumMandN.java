package com.day1.java;

import java.util.Scanner;

public class SumOfNumMandN {
    public static void main(String[] args) {

        int sum =0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter M value:");
        int m = scanner.nextInt();

        System.out.println("enter N value:");
        int n = scanner.nextInt();

        for ( int i = m; i<=n ;i++){

             sum = sum+i;


        }
        System.out.println("the sum of "+m+"and "+n+"is :"+sum);
scanner.close();
    }

}
