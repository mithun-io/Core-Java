package com.logics.number;

public class Thirteen {
    // Write a program to find the factorial of a given number using a loop.
    static void main(String[] args) {
        int num = 5;
        long fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        System.out.println("Factorial of a number " + num + " is " + fact);
    }
}

/*
Output:

Factorial of a number 5 is 120
 */