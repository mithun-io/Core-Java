package com.logics.string;

// Write a Java program to reverse two strings and separate vowels and consonants from a given string.
public class Seven {
    static String reverse(String s) {
        String result = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            result += s.charAt(i);
        }
        return result;
    }

    static void main(String[] args) {
        String s = "Exception Handling";
        String vowels = s.replaceAll("[^AEIOUaeiou]", "");
        String consonants = s.replaceAll("[AEIOUaeiou\\s]", "");

        System.out.println(reverse(s.substring(0, 9)) + s.substring(9)); // Reverse only Exception
        System.out.println(s.substring(0, 10) + reverse(s.substring(9))); // Reverse only Handling
        System.out.println(vowels + " " + consonants); // Print vowels & consonants
        System.out.println(vowels.length() + " " + consonants.length()); // Print the length of vowels and consonants
        System.out.println(reverse(vowels) + " " + consonants); // Reverse only vowels
        System.out.println(vowels + " " + reverse(consonants)); // Reverse only consonants
    }
}

/*
Output:

noitpecxE Handling

Exception gnildnaH

Eeioai xcptnHndlng

6 11

iaoieE xcptnHndlng

Eeioai gnldnHntpcx
 */