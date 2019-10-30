package com.algo.dynamic;

import java.util.Arrays;

/**
 * Ugly numbers are dividable by 2,3,5(and its powers). In result returning 1.
 */
public class UglyNumbers {
    public static void main(String[] args) {

    }

    static boolean isUglySimple(int value) {
        value = valueReduction(value, 2);
        value = valueReduction(value, 3);
        value = valueReduction(value, 5);

        return value == 1;
    }

    private static int valueReduction(int dividend, int divisor) {
        while (dividend % divisor == 0) {
            dividend /= divisor;
        }

        return dividend;
    }

    static int findNthUglyNumber(int n) {
        int i = 1;
        int counter = 1;

        while (n > counter) {
            i++;

            if(isUglySimple(i)) {
                counter++;
            }

        }

        return i;
    }

    static int findNthUglyDynamic(int value) {
        int[] uglies = new int[value];
        uglies[0] = 1;
        int i2, i3, i5;
        i2=i3=i5=0;
        int ugly2 = 2;
        int ugly3 = 3;
        int ugly5 = 5;

        for (int i = 1; i < value; i++) {
            int uglyNumber = Math.min(ugly2, Math.min(ugly3, ugly5));

            uglies[i] = uglyNumber;
            if (uglyNumber == ugly2) {
                i2++;
                ugly2 = uglies[i2] * 2;
            }

            if (uglyNumber == ugly3) {
                i3++;
                ugly3 = uglies[i3] * 3;
            }

            if (uglyNumber == ugly5) {
                i5++;
                ugly5 = uglies[i5] * 5;
            }
        }

        return uglies[value-1];
    }
}
