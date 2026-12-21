package com.logics.number;

public class Eight {
    // Write a Java method to find the single-digit sum of a given number by repeatedly adding its digits until a single-digit number is obtained.
    static int singleValue(int num) {
        while (num > 9) {
            int sum = 0;
            while (num != 0) {
                int remainder = num % 10;
                sum += remainder;
                num /= 10;
            }
            num = sum;
        }
        return num;
    }

    // Write a Java program to repeatedly find the sum of squares of the digits of a given number until a single-digit number is obtained.
    static int squaringUp(int num) {
        while (num > 9) {
            int sum = 0;
            while (num != 0) {
                int remainder = num % 10;
                sum += (remainder * remainder);
                num /= 10;
            }
            num = sum;
        }
        return num;
    }

   // Write a program to print the happy number.
    static void happy(int num) {
        int copy = num;
         while (num > 9) {
             int sum = 0;
             while (num != 0) {
                 int remainder = num % 10;
                 sum += (remainder * remainder);
                 num /= 10;
             }
             num = sum;
         }
         if (num == 1 || num == 7) {
             System.out.println(copy + " is a happy number");
         } else {
             System.out.println(copy + " is not a happy number");
         }
    }

    static void main(String[] args) {
        System.out.println("Single digit by adding value is : " + singleValue(9482));
        System.out.println("Single digit by squaring up the value is: " + squaringUp(13));
        happy(100);
    }
}

/*
Output:

Single digit by adding value is : 5
Single digit by squaring up the value is: 1
100 is a happy number
 */