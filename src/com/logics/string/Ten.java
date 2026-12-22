package com.logics.string;

// Write a program to remove the adjacent words of a sentence.
public class Ten {
    static void main(String[] args) {
        String str = "Hi hI how HI HoW hoW aRE hOw Are YOU yOU";
        String[] arr = str.split(" ");
        for (int i = 0; i < arr.length - 1; i++) {
            if (!arr[i].equalsIgnoreCase(arr[i + 1])) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.print(arr[arr.length - 1]);
    }
}

/*
Output:

hI how HI hoW aRE hOw Are yOU
 */