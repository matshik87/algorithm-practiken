package com.hakerrank.problemsolving;

import java.math.BigInteger;

public class BigFactorials {
    static void extraLongFactorials(int n) {
        BigInteger value = BigInteger.valueOf(n);
        System.out.println(factorial(value).toString());
    }

    static BigInteger factorial(BigInteger nbr) {
        if (nbr == null || nbr.intValue() <= 1) {
            return BigInteger.ONE;
        }

        return nbr.multiply(factorial(BigInteger.valueOf(nbr.longValue() -1)));
    }

    public static void main(String[] args) {
        extraLongFactorials(25);
    }
}
