package com.logics.string;

public class Nine {

    // Write a program to find the characters that occur at least once (frequency).
    static void frequency(String s) {
        int[] arr = new int[127];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i); // char c = Character.toLowerCase(s.charAt(i)); (Ignores Case)
            arr[c]++;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                System.out.println((char) i + " occurs " + arr[i] + " times");
            }
        }
    }

    // Write a program to find the characters that occur more than once (duplicate).
    static void duplicates(String s) {
        int[] arr = new int[127];
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            arr[c]++;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 1) {
                System.out.println((char) i + " occurs " + arr[i] + " times");
            }
        }
    }

    // Write a program to find the characters that occur exactly once (unique).
    static void unique(String s) {
        int[] arr = new int[127];
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            arr[c]++;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                System.out.println((char) i + " occurs only " + arr[i] + " time");
            }
        }
    }

    // Write a program to print the frequency of uppercase characters in a given String.
    static void frequencyUppercase(String s) {
        int[] arr = new int[127];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            arr[c]++;
        }
        for (int i = 65; i < 90; i++) {
            if (arr[i] != 0) {
                System.out.println((char) i + " occurs " + arr[i] + " time");
            }
        }
    }

    // Write a program to print the frequency of lowercase characters in a given String.
    static void frequencyLowercase(String s) {
        int[] arr = new int[127];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            arr[c]++;
        }
        for (int i = 97; i < 122; i++) {
            if (arr[i] != 0) {
                System.out.println((char) i + " occurs " + arr[i] + " times");
            }
        }
    }

    // Write a program to print the first repeated character in a given String.
    static void firstRepeatedC(String s) {
        int[] arr = new int[127];
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            arr[c]++;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 1) {
                System.out.println((char) i + " is the first repeated character");
                return; // break statement execution continuous but return statement execution stops entirely
            }
        }
        System.out.println("No repeated character found");
    }

    // Write a program to print the first non-repeated character in a given String.
    static void firstNonRepeatedC(String s) {
        int[] arr = new int[127];
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            arr[c]++;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                System.out.println((char) i + " is the first non-repeated character");
                return;
            }
        }
        System.out.println("No non-repeated character found");
    }

    // Write a program to print the frequency of each vowel in a given String.
    static void fVowel(String s) {
        int[] arr = new int[127];
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            arr[c]++;
        }
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        boolean found = false;
        for (int i = 0; i < vowels.length; i++) {
            if (arr[vowels[i]] != 0) {
                System.out.println(vowels[i] + " occurs " + arr[vowels[i]] + " times");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vowels found");
        }
    }

    static void main(String[] args) {
        frequency("Malayalam");
        duplicates("Malayalam");
        unique("Malayalam");
        frequencyUppercase("Malayalam");
        frequencyLowercase("Malayalam");
        firstRepeatedC("Malayalam");
        firstNonRepeatedC("Malayalam");
        fVowel("Malayalam");
    }
}

/*
Output:

M occurs 1 times
a occurs 4 times
l occurs 2 times
m occurs 1 times
y occurs 1 times

a occurs 4 times
l occurs 2 times
m occurs 2 times

y occurs only 1 time

M occurs 1 time

a occurs 4 times
l occurs 2 times
m occurs 1 times
y occurs 1 times

a is the first repeated character

y is the first non-repeated character

a occurs 4 times
 */