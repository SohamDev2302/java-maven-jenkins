package com.example;

public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        int num1 = 10;
        int num2 = 20;

        int result = add(num1, num2);

        System.out.println("Addition Result: " + result);
        System.out.println("Hello, World!");
    }
}