package com.logics.number;

import java.util.Random;

// Write a program to print a random number using Random class.
public class Ten {
    static void main(String[] args) {
        Random random = new Random();
        int num = random.nextInt(8999) + 1000;
        System.out.println(num);
    }
}

/*
Output:

5890
 */