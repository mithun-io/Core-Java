package com.logics.string;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class One {
    // Write a program to check whether two given strings are anagrams of each other.
    static void anagram() {
        String s1 = "race";
        String s2 = "care";

        if (s1.length() != s2.length()) {
            System.out.println(s1 + " and " + s2 + " Strings are not an anagram");
            return;
        }

        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        if (Arrays.equals(c1, c2)) {
            System.out.println("Given two Strings are anagrams of each other.");
        } else {
            System.out.println("Given two String are not an anagrams of each other");
        }
    }

    // Write a program to check whether a given string is a pangram or not.
    static void panagram() {
        String str = "The quick Brown fox jumps over the lazy dog", copy = str;
        str = str.replace(" ", "").toLowerCase();

        Set<Character> set = new TreeSet<>();
        for (int i = 0; i < str.length(); i++) {
            set.add(str.charAt(i));
        }

        if (set.size() == 26) {
            System.out.println("Given String is " + copy + " is a panagram");
        } else {
            System.out.println("Given String is not a panagram");
        }
    }

    static void main(String[] args) {
        anagram();
        panagram();
    }
}

/*
Output:

Given two Strings are anagrams of each other.
Given String is The quick Brown fox jumps over the lazy dog is a panagram
 */
