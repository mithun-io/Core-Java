package com.logics.number;

// Write a program to print fibonacci series up to n terms.
public class   Eleven {
    static void main(String[] args) {
        int first = 0, second = 1, sum = 0, range = 9;
        System.out.print(first + " " + second + " ");
        for (int i = 2; i <= range; i++) {
            sum = first + second;
            System.out.print(sum + " ");
            first = second;
            second = sum;
        }
    }
}

/*
Output:

0 1 1 2 3 5 8 13 21 34
 */