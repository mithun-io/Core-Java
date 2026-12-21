package com.logics.number;

public class Nine {
    // Write a program to check whether it is armstrong number or not.
    static void armstrong() {
        int num = 153, none = num, copy = num, sum = 0, count = 0;
        while (none != 0) {
            count++;
            none /= 10;
        }
        while (num != 0) {
            int remainder = num % 10;
            sum += Math.pow(remainder, count);
            num /= 10;
        }
        if (copy == sum) {
            System.out.println(copy + " is a armstrong number");
        } else {
            System.out.println(copy + " is not a armstrong number");
        }
    }

    // Write a program to check whether it is disarium number or not.
    static void disarium() {
        int num = 135, none = num, copy = num, sum = 0, count = 0;
        while (none != 0) {
            count++;
            none /= 10;
        }
        while (num != 0) {
            int remainder = num % 10;
            sum += Math.pow(remainder, count);
            count--;
            num /= 10;
        }
        if (copy == sum) {
            System.out.println(copy + " is a disarium number");
        } else {
            System.out.println(copy + " is not a disarium number");
        }
    }

    static void main(String[] args) {
        armstrong();
        disarium();
    }
}

/*
Output:

153 is a armstrong number
135 is a disarium number
 */