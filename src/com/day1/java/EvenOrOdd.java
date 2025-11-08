package com.day1.java;

import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the first value:");
        int a = scanner.nextInt();

        if (a%2 ==0){
            System.out.println("even value");
        }else {
            System.out.println("odd value");
        }

    }
}
