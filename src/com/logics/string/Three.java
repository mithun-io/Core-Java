package com.logics.string;

public class Three {
    static void subString(String str) {
        System.out.println(str.substring(0, 6));
        System.out.println(str.substring(6, 10));
        System.out.println(str.substring(10));
    }

    static void firstSecondHalf(String str) {
        System.out.println(str.substring(0, (str.length() + 1) / 2)); // First Half
        System.out.println(str.substring((str.length() + 1) / 2)); // Second Half
    }

    static void main(String[] args) {
        subString("MethodOverLoading");
        firstSecondHalf("MethodOverLoading");
    }
}

/*
Output:

Method
Over
Loading

MethodOve
rLoading
 */