package com.logics.number;

// Write a java program to check whether the year is leap year or not.
public class Two {
    static void check(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is not a leap year");
        }
    }

    static void main(String[] args) {
        check(2028);
    }
}

/*
Output:

2028 is a leap year
 */