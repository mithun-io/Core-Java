package com.logics.number;

public class Seven {

    // Write a program to swap the numbers using temp variable.
    static void usingTemp() {
        int a = 10, b = 20;
        System.out.println("Before Swapping: " + a + " " + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("After Swapping: " + a + " " + b);
    }

    // Write a program to swap the numbers without using temp variable.
    static void withoutTemp() {
        int a = 10, b = 20;
        System.out.println("Before Swapping: " + a + " " + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After Swapping: " + a + " " + b);
    }

    // Write a program to swap the numbers XOR operator
    static void usingXOR() {
        int a = 10, b = 20;
        System.out.println("Before Swapping: " + a + " " + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After Swapping: " + a + " " + b);
    }

    static void main(String[] args) {
        usingXOR();
    }
}
