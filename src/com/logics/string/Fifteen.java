package com.logics.string;

import java.util.HashSet;
import java.util.Set;

// Write a program to print the common characters found in two String using collection.
public class Fifteen {
    static void main(String[] args) {
        String x = "race";
        String y = "care";
        Set<Character> s1 = new HashSet<>();
        for (char c1 : x.toCharArray()) {
            s1.add(c1);
        }
        Set<Character> s2 = new HashSet<>();
        for (char c2 : y.toCharArray()) {
            s2.add(c2);
        }
        s1.retainAll(s2);
        System.out.println("Common characters found between two Strings are " + s1);
    }
}

/*
Ouput:

Common characters found between two Strings are [a, r, c, e]
 */