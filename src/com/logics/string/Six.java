package com.logics.string;

public class Six {
    // Write a program to reverse a String.
    static void reverse() {
        String str = "java", result = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            result += str.charAt(i);
        }
        System.out.println(result);
    }

    // Write a program to reverse a String without built-in function.
    static void reverseWithoutBFunc() {
        String str = "Oracle";
        char[] c = str.toCharArray();
        int i = 0, j = c.length - 1;
        while (i < j) {
            char temp = c[i];
            c[i] = c[j];
            c[j] = temp;
            i++;
            j--;
        }
        System.out.println(c);
    }

    // Write a program to reverse a sentence (only words in a sentence).
    static void reverseSentence() {
        String str = "Hello World";
        String[] s = str.split(" ");
        int i = 0, j = s.length - 1;
        while (i < j) {
            String temp = s[i];
            s[i] = s[j];
            s[j] = temp;
            i++;
            j--;
        }
        for (int k = 0; k < s.length; k++) {
            System.out.print(s[k] + " ");
        }
    }

    // Write a program to reverse a sentence along with the characters.
    static void reverseSentenceAWC() {
        String str = "Hello, How are you";
        String[] s = str.split("");
        int i = 0, j = s.length - 1;
        while (i < j) {
            String temp = s[i];
            s[i] = s[j];
            s[j] = temp;
            i++;
            j--;
        }
        for (int k = 0; k < s.length; k++) {
            System.out.print(s[k]);
        }
    }

    // Write a program to reverse a sentence with the same index.
    static void reverseWithSI() {
        String s = "I Love Pizza";
        char[] c = new char[s.length()];
        int j = s.length() - 1;
        for (int i = 0; i < c.length; i++) {
            if (s.charAt(i) == ' ') {
                c[i] = ' ';
            } else {
                while (s.charAt(j) == ' ') {
                    j--;
                }
                c[i] = s.charAt(j--);
            }
        }
        System.out.print(c);
    }

    // Write a program to reverse only the alphabets without changing the index of special characters.
    static void reverseWithoutSC() {
        String str = "@I$Love#Java&";
        char[] c = str.toCharArray();
        int i = 0, j = c.length - 1;
        while (i < j) {
            if (!Character.isLetter(c[i])) {
                i++;
            } else if (!Character.isLetter(c[j])) {
                j--;
            } else {
                char temp = c[i];
                c[i] = c[j];
                c[j] = temp;
                i++;
                j--;
            }
        }
        System.out.println(c);
    }

    static void main(String[] args) {
        reverse();
        reverseWithoutBFunc();
        reverseSentence();
        reverseSentenceAWC();
        reverseWithSI();
        reverseWithoutSC();
    }
}

/*
Output:

avaj

elcarO

World Hello

uoy era woH ,olleH

a zziP evoLI

@a$vaJe#voLI&
 */