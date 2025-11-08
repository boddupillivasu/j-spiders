package com.day1.java;

import java.util.Scanner;

public class ProductOfMandN {
    public static void main(String[] args) {
        int product =1;
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter M value:");
        int m = scanner.nextInt();

        System.out.println("enter N value:");
        int n = scanner.nextInt();

        for (int i =m ; i<= n; i++){

            product *=i;

        }

        System.out.println("product of"+m+"and"+n+"is:"+product);
    }
}
