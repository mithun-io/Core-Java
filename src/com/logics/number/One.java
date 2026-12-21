package com.logics.number;

public class One {
    // Write a program to print first half of the numbers.
    static void caseOne(int start, int end) {
        int mid = (start + end) / 2;
        System.out.println("First half");
        for (int i = start; i <= mid; i++) {
            System.out.println(i);
        }
    }

    // Write a program to print second half of the numbers.
    static void caseTwo(int start, int end) {
        int mid = (start + end) / 2;
        System.out.println("Second half");
        for (int i = mid + 1; i <= end; i++) {
            System.out.println(i);
        }
    }

    // Write a program to print first half of the numbers in a reverse order.
    static void caseThree(int start, int end) {
        int mid = (start + end) / 2;
        System.out.println("First half in a reverse order");
        for (int i = mid; i >= start; i--) {
            System.out.println(i);
        }
    }

    // Write a program to print second half of the numbers in a reverse order.
    static void caseFour(int start, int end) {
        int mid = (start + end) / 2;
        System.out.println("Second half in a reverse order");
        for (int i = end; i >= mid + 1; i--) {
            System.out.println(i);
        }
    }

    static void main(String[] args) {
        caseOne(1, 6);
        caseTwo(1, 6);
        caseThree(1, 6);
        caseFour(1, 6);
    }
}

/*
Output:

First half
1
2
3
Second half
4
5
6
First half in a reverse order
3
2
1
Second half in a reverse order
6
5
4
 */