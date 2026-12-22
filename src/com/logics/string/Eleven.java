package com.logics.string;

public class Eleven {
    static void ascii() {
        for (int i = 0; i <= 127; i++) {
            System.out.println((char) i);
        }
    }

    static void convertACharacter() {
        char c1 = 'A';
        c1 = (char) (c1 + 32);
        System.out.println(c1);

        char c2 = 'a';
        c2 = (char) (c2 - 32);
        System.out.println(c2);
    }

    static void upperToLower() {
        String s = "MethodOverLoading", result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                result += (char) (c + 32);
            } else if (c >= 'a' && c <= 'z') {
                result += (char) (c - 32);
            } else {
                result += c;
            }
        }
        System.out.println(result);
    }

    static void ceaserCipherLowercase() {
        String s = "MethodOverLoading", result = "";
        int shift = 4;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z') {
                c = (char) (c + shift);
                if (c > 'z') {
                    c -= c - 26;
                }
            }
            result += c;
        }
        System.out.println(result);
    }

    static void ceaserCipherUppercase() {
        String s = "MethodOverLoading", result = "";
        int shift = 4;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                c = (char) (c + shift);
                if (c > 'Z') {
                    c -= c - 26;
                }
            }
            result += c;
        }
        System.out.println(result);
    }

    static void convertBOMajority() {
        String s = "MethODOVerloadING", result = "";
        int upper = 0, lower = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                upper++;
            } else if (c >= 'a' && c <= 'z') {
                lower++;
            }
        }
        if (upper > lower) {
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c >= 'a' && c <= 'z') {
                    c = (char) (c - 32);
                }
                result += c;
            }
        } else if (lower > upper) {
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c >= 'A' && c <= 'Z') {
                    c = (char) (c + 32);
                }
                result += c;
            }
        } else {
            result = s;
        }
        System.out.println(result);
    }

    static void firstLetterCaps() {
        String s = "method overloading", result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (i == 0 || s.charAt(i - 1) == ' ') {
                if (c >= 'a' && c <= 'z') {
                    c = (char) (c - 32);
                }
            }
            result += c;
        }
        System.out.println(result);
    }

    static void firstLastCaps() {
        String s = "method overloading", result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((i == 0 || s.charAt(i - 1) == ' ') || (i == s.length() - 1 || s.charAt(i + 1) == ' ')) {
                if (c >= 'a' && c <= 'z') {
                    c = (char) (c - 32);
                }
            }
            result += c;
        }
        System.out.println(result);
    }

    static void converVowels() {
        String s = "method overloading", vowels = "AEIOUaeiou", result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (vowels.indexOf(c) != -1) {
                if (c >= 'A' && c < 'Z') {
                    c = (char) (c + 32);
                } else if (c >= 'a' && c <= 'z') {
                    c = (char) (c - 32);
                }
            }
            result += c;
        }
        System.out.println(result);
    }

    static void convertConsonants() {
        String s = "method overloading", vowels = "AEOIUaeiou", result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) && vowels.indexOf(c) == -1) {
                if (c >= 'A' && c <= 'Z') {
                    c = (char) (c + 32);
                } else if (c >= 'a' && c <= 'z') {
                    c = (char) (c - 32);
                }
            }
            result += c;
        }
        System.out.println(result);
    }

    static void main(String[] args) {
        convertACharacter();
        upperToLower();
        ceaserCipherLowercase();
        ceaserCipherUppercase();
        convertBOMajority();
        firstLetterCaps();
        firstLastCaps();
        converVowels();
        convertConsonants();
    }
}

/*
Output:

a
A

mETHODoVERlOADING

MixlshOzivLsehmrk

QethodSverPoading

methodoverloading

Method Overloading

MethoD OverloadinG

mEthOd OvErlOAdIng

MeTHoD oVeRLoaDiNG
 */