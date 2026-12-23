package com.logics.string;

import java.util.LinkedHashMap;
import java.util.Map;

public class Sixteen {
    static void frequency(String s) {
        Map<Character, Integer> m = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : m.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    static void duplicates(String s) {
        Map<Character, Integer> m = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : m.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

    static void unique(String s) {
        Map<Character, Integer> m = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : m.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

    static void frequencyInSentence(String s) {
        String[] str = s.split(" ");
        Map<String, Integer> m = new LinkedHashMap<>();
        for (String s1 : str) {
            m.put(s1, m.getOrDefault(s1, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : m.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    static void duplicatesInSentence(String s) {
        String[] str = s.split(" ");
        Map<String, Integer> m = new LinkedHashMap<>();
        for (String s1 : str) {
            m.put(s1, m.getOrDefault(s1, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : m.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

    static void uniqueInSentence(String s) {
        String[] str = s.split(" ");
        Map<String, Integer> m = new LinkedHashMap<>();
        for (String s1 : str) {
            m.put(s1, m.getOrDefault(s1, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : m.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        }
    }

    static void main(String[] args) {
        frequency("aabbccddee");
        duplicates("abbccddee");
        unique("abbccddee");
        frequencyInSentence("Hi, Hi, How are are you you");
        duplicatesInSentence("Hi, Hi, How are are you you");
        uniqueInSentence("Hi, Hi, How are are you you");
    }
}

/*
Output:

a -> 2
b -> 2
c -> 2
d -> 2
e -> 2

b -> 2
c -> 2
d -> 2
e -> 2

a -> 1

Hi, -> 2
How -> 1
are -> 2
you -> 2

Hi, -> 2
are -> 2
you -> 2

How -> 1
 */