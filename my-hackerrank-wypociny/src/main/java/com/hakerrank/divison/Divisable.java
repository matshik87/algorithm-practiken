package com.hakerrank.divison;

import java.util.Arrays;
import java.util.List;

public class Divisable {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(nonDivisibleSubset(1, list));
    }

    public static int nonDivisibleSubset(int k, List<Integer> s) {
        if (k == 1) {
            return k;
        }
        int size = s.size();
        int[] result = new int[k];
        for (int i = 0; i < size; i++) {
            result[s.get(i) % k]++;
        }

        int resultValue = 0;
        for (int i = 1; i < (k / 2) + 1; i++) {
            if (k - i != i) {
                resultValue += Math.max(result[k - i], result[i]);
            } else {
                if (result[i] > 0) {
                    resultValue++;
                }
            }
        }
        if (k % 2 == 0) {
            resultValue++;
        }
        return resultValue;
    }
}
