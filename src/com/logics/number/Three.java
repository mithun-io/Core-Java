package com.logics.number;

// Write a java program to count the numbers.
public class Three {
    static void main(String[] args) {
        int x = 101010, count = 0;
        while (x != 0) {
            count++;
            x /= 10;
        }
        System.out.println(count);
    }
}

/*
Output:

6
 */