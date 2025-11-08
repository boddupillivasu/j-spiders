package com.day1.java;

import java.util.Scanner;

public class CubeOfNum {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the value");
        int num = scanner.nextInt();

        int cube = num*num*num;

        System.out.println("the cube of num:"+cube);
    }
}
