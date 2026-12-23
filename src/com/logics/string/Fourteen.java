package com.logics.string;

import java.util.Arrays;
import java.util.List;

// Write a program to search and sort the elements in a given list.
public class Fourteen {
    static void main(String[] args) {
        List<String> l = Arrays.asList("Cherry", "Fig", "Apricot", "Butternut", "Squash", "Guava", "Kiwi", "Elderberry", "Lemon", "Honeydew Melon");
        String search = "Lemon";
        boolean found = false;

        // Searching the element
        for (int i = 0; i < l.size(); i++) {
            if (l.get(i).equals(search)) {
                found = true;
                System.out.println(search + " found at the index of " + i);
            }
        }
        if (!found) {
            System.out.println(search + " not found");
        }

        // Sorting the elements
        for (int i = 0; i < l.size() - 1; i++) {
            for (int j = 0; j < l.size() - 1 - i; j++) {
                if (l.get(j).compareTo(l.get(j + 1)) > 0) {
                    String temp = l.get(j);
                    l.set(j, l.get(j + 1));
                    l.set(j + 1, temp);
                }
            }
        }
        System.out.println(l);
    }
}

/*
Output:

Lemon found at the index of 8
[Apricot, Butternut, Cherry, Elderberry, Fig, Guava, Honeydew Melon, Kiwi, Lemon, Squash]
 */