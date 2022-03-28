package com.hakerrank.problemsolving.divisible;

public class NonDivisibleSet {

    public static int nonDivisibleSubset(int k, int[] s) {
        int[] countArr = new int[k];
        for (int i = 0; i < s.length; i++) {
            countArr[s[i] % k]++;
        }

        int count = Math.min(countArr[0], 1);
        for (int i = 1; i < countArr.length; i++) {
            if (i != k - i) {
                count += Math.max(countArr[i], countArr[k - i]);
            }
        }

        if (k % 2 == 0) {
            count++;
        }
        return count;
    }


    public static void main(String[] args) {
        System.out.println(nonDivisibleSubset(7, new int[]{278, 576, 496, 727, 410, 124, 338, 149, 209, 702, 282, 718, 771, 575, 436}));
    }
}
