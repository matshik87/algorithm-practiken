package com.hakerrank.problemsolving.factors;

import java.util.ArrayList;
import java.util.List;

public class FactorTry {
    public static void main(String[] args) {
        int[] a = {2, 4};
        int[] b = {16, 32, 96};
        System.out.print(getTotal(a, b));
    }

    static int getTotal(int[] a, int[] b) {
        if (a == null || b == null) {
            return 0;
        }

        int l = common_lcm(a);
        int f = common_gcd(b);

        int count = 0;
        for (int i = l; i <= f; i += l) {
            if (f % i == 0) count++;
        }

        return count;
    }

    static int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    static int common_lcm(int[] a) {
        int result = a[0];
        for (int i = 1; i < a.length; i++) {
            result = lcm(result, a[i]);
        }

        return result;
    }

    static int gcd(int a, int b) {
        if (a > 0) {
            return gcd(b % a, a);
        }

        return b;
    }

    static int common_gcd(int[] a) {
        int result = a[0];
        for (int i = 1; i < a.length; i++) {
            result = gcd(result, a[i]);
        }
        return result;
    }
}
