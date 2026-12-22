package com.logics.string;


public class Five {
    // Write a Java program to print all possible combinations of a given string.
    static void combination(String str, String result, int index) {
        if (!result.isEmpty()) {
            System.out.println(result);
        }

        for (int i = index; i < str.length(); i++) {
            combination(str, result + str.charAt(i), i + 1);
        }
    }

    static void main(String[] args) {
        combination("abc", "", 0);
    }
}

/*
Output:

a
ab
abc
ac
b
bc
c
 */