package com.logics.number;

public class Twelve {
    // Write a program to check whether the given number is prime or not.
    static void prime() {
        int num = 7;
        boolean flag = true;
        while (num <= 1) {
            flag = false;
            break;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                flag = false;
                break;
            }
        }
        if (flag) {
            System.out.println(num + " is a prime number");
        } else {
            System.out.println(num + " is not a prime number");
        }
    }

    // Write a program to print the next prime number.
    static void nextPrimeNumber() {
        int num = 7;
        for (int j = num + 1; j < 100; j++) {
            boolean flag = true;
            if (j <= 1) {
                flag = false;
                break;
            } else {
                for (int i = 2; i <= Math.sqrt(j); i++) {
                    if (j % i == 0) {
                        flag = false;
                        break;
                    }
                }
            }
            if (flag) {
                System.out.println("Next prime number after " + num + " is " + j);
                break;
            }
        }
    }

    // Write a program to print all the prime numbers.
    static void allPrimeNumber() {
        for (int j = 1; j < 26; j++) {
            int num = j;
            boolean flag = true;
            if (j <= 1) {
                flag = false;
            } else {
                for (int i = 2; i <= Math.sqrt(j); i++) {
                    if (j % i == 0) {
                        flag = false;
                        break;
                    }
                }
            }
            if (flag) {
                System.out.print(j + " ");
            }
        }
    }

    static void main(String[] args) {
        prime();
        nextPrimeNumber();
        allPrimeNumber();
    }
}

/*
Output:

7 is a prime number
Next prime number after 7 is 11
2 3 5 7 11 13 17 19 23
 */