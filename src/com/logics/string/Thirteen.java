package com.logics.string;

import java.util.*;

public class Thirteen {
    // Write a program to count the vowels in a given String using collection.
    static void countVowels(String s) {
        int count = 0;
        Set<Character> s1 = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
        for (char c : s.toCharArray()) {
            if (s1.contains(c)) {
                count++;
            }
        }
        System.out.println("Found " + count + " vowels");
    }

    // Write a program to print the vowels in a given String using collection.
    static void printVowels(String s) {
        Set<Character> s1 = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));
        List<Character> l1 = new ArrayList<>();
        for (char c : s.toCharArray()) {
            if (s1.contains(c)) {
                l1.add(c);
            }
        }
        System.out.println("Found " + l1 + " with the size " + l1.size());
    }

    static void main(String[] args) {
        countVowels("Java is a OOP language".toLowerCase());
        printVowels("Java is a robust language".toLowerCase());
    }
}

/*
Output:

Found 10 vowels
Found [a, a, i, a, o, u, a, u, a, e] with the size 10
 */