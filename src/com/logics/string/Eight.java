package com.logics.string;

public class Eight {
    // Write a program to check whether the String is palindrome or not.
    static void palindrome(String str) {
        String result = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            result += str.charAt(i);
        }
        if (str.equalsIgnoreCase(result)) {
            System.out.println(str + " is a palindrome");
        } else {
            System.out.println(str + " is not a palindrome");
        }
    }

    // Write a program to check whether the String is palindrome or not without using built-in function.
    static void palindromeWBF(String str) {
        char[] c = str.toCharArray();
        int i = 0, j = c.length - 1;
        while (i < j) {
            if (Character.toLowerCase(c[i]) != Character.toLowerCase(c[j])) {
                System.out.println(str + " is not a palindrome");
                return;
            }
            i++;
            j--;
        }
        System.out.println(str + " is a palindrome");
    }

    static void main(String[] args) {
        palindrome("Malayalam");
        palindromeWBF("Level");
    }
}

/*
Output:

Malayalam is a palindrome
Level is a palindrome
 */