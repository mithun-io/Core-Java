package com.logics.number;

public class Four {
    // Write a java program to convert from integer to binary.
    static void I2B() {
        int num = 10;
        String s = "";
        while (num != 0) {
            int remainder = num % 2;
            s = remainder + s;
            num /= 2;
        }
        System.out.println("Binary is " + s);
    }

    // Write a java program to convert from binary to integer.
    static void B2I() {
        String binary = "1010";
        int result = 0, power = 1;
        for (int i = binary.length() - 1; i >= 0; i--) {
           int digit = binary.charAt(i) - '0';
           result += digit * power;
           power *= 2;
        }
        System.out.println("Integer is " + result);
    }

    static void main(String[] args) {
        I2B();
        B2I();
    }
}

/*
Output:

Binary is 1010
Integer is 10
 */