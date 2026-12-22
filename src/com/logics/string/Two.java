package com.logics.string;

public class Two {
    // Write a program to replace a character in a string.
    static void replaceCharacter() {
        String str = "BANANA";
        System.out.println(str.replace("A", "O"));
    }

    // Write a program to replace the space in a string.
    static void replaceSpace() {
        String str = "how           are         you";
        System.out.println(str.replaceAll(" +", " "));
    }

    // Write a program to replace vowels and consonants.
    static void replaceVowelsConsonants() {
        String str = "MetHodOverLoadIng";
        System.out.println(str.replaceAll("[AEIOUaeiou]", "")); // Replace only vowels.
        System.out.println(str.replaceAll("[^AEIOUaeiou]", "")); // Replace only consonants.
    }

    // Write a program to replace uppercase, lowercase, special characters, numbers in a given string.
    static void multipleReplacement() {
        String str = "@#Me3TH4&*oD5O*#@V73eRl!@#Oa43d%$In32G";
        System.out.println(str.replaceAll("[A-Z]", "")); // Replace uppercase characters.
        System.out.println(str.replaceAll("[a-z]", "")); // Replace lowercase characters.
        System.out.println(str.replaceAll("[0-9]", "")); // Replace numbers.
        System.out.println(str.replaceAll("[^A-Za-z0-9]", "")); // Replace special characters.
        System.out.println(str.replaceAll("[A-Za-z0-9]", "")); // Replace alphanumeric characters.
        System.out.println(str.replaceAll("[^A-za-z]", "")); // Replace numbers and special characters.
    }


    static void main(String[] args) {
        replaceCharacter();
        replaceSpace();
        replaceVowelsConsonants();
        multipleReplacement();
    }
}

/*
Output:

BONONO

how are you

MtHdvrLdng
eoOeoaI

@#e34&*o5*#@73el!@#a43d%$n32
@#M3TH4&*D5O*#@V73R!@#O43%$I32G
@#MeTH&*oDO*#@VeRl!@#Oad%$InG
Me3TH4oD5OV73eRlOa43dIn32G
@#&**#@!@#%$
MeTHoDOVeRlOadInG
 */