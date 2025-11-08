package com.day1.java;

import java.util.Scanner;

public class CountOfMandN {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter M value:");
        int m = scanner.nextInt();

        System.out.println("enter N value:");
        int n = scanner.nextInt();

         int count = 0;

        for (int i =m ; i>= n; i--){

           count++;

        }

        System.out.println("count of"+m+"and"+n+"is:"+count);
    }
}
