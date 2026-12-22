package com.logics.string;

/*
Write a Java program to extract the last n characters from a given string and repeat those extracted characters n times to generate a new string.
Input: hello
Output: llollollo
 */
public class Four {
    static void main(String[] args) {
        int n = 3;
        String str = "hello", result = "", last = str.substring(str.length() - n);

        for (int i = 0; i < n; i++) {
            result += last;
        }
        System.out.println(result);
    }
}

/*
Output:

llollollo
 */