package com.logics.number;

public class Six {
    // Write a program to reverse the given number.
    static void reverse() {
        int num = 342, result = 0;
        while (num != 0) {
            int remainder = num % 10;
            result = result * 10 + remainder;
            num /= 10;
        }
        System.out.println("Reversed: " + result);
    }

    // Write a program to check whether the number is palindrome or not.
    static void palindrome() {
        int num = 121, copy = num, result = 0;
        while (num != 0) {
            int remainder = num % 10;
            result = result * 10 + remainder;
            num /= 10;
        }
        if (copy == result) {
            System.out.println(copy + " is a palindrome number");
        } else {
            System.out.println(copy + " is not a palindrome number");
        }
    }

    static void main(String[] args) {
        reverse();
        palindrome();
    }
}

/*
Output:

Reversed: 243
121 is a palindrome number
 */
