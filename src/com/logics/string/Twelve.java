package com.logics.string;

import java.util.LinkedHashSet;
import java.util.Set;

public class Twelve {
    // Write a program to remove the duplicates from a given String using collections.
    static void duplicateFWord(String s) {
        Set<Character> set = new LinkedHashSet<>();
        for (char c1 : s.toCharArray()) {
            set.add(c1);
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (char c2 : set) {
            stringBuilder.append(c2).append(" ");
        }
        System.out.println(stringBuilder);
    }

    // Write a program to remove the duplicates from a given sentence using collections.
    static void duplicateFSentence(String s) {
        String[] str = s.split(" ");
        Set<String> set = new LinkedHashSet<>();
        for (String s1 : str) {
            set.add(s1);
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String s2 : set) {
            stringBuilder.append(s2).append(" ");
        }
        System.out.println(stringBuilder);
    }

    static void main(String[] args) {
        duplicateFWord("aabbccddee");
        duplicateFSentence("Hi, Hi, How How are are you you");
    }
}

/*
Output:

a b c d e
Hi, How are you
 */