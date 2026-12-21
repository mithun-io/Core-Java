package com.logics.pattern;

public class One {
    static void basicPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void firstPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i <= j) {
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    static void secondPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j >= 1; j--) {
                if (i >= j) {
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    static void thirdPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i >= j) {
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    static void fourthPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j >= 1; j--) {
                if (i >= j) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    static void fifthPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 5; j >= 1; j--) {
                if (i <= j) {
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    static void sixthPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i <= j) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        basicPattern();
        firstPattern();
        secondPattern();
        thirdPattern();
        fourthPattern();
        fifthPattern();
        sixthPattern();
    }
}

/*
Output:

* * * * *
* * * * *
* * * * *
* * * * *
* * * * *

* * * * *
 * * * *
  * * *
   * *
    *

    *
   * *
  * * *
 * * * *
* * * * *

*
* *
* * *
* * * *
* * * * *

        *
      * *
    * * *
  * * * *
* * * * *

* * * * *
* * * *
* * *
* *
*

* * * * *
  * * * *
    * * *
      * *
        *
 */