package com.hakerrank.problemsolving.plusminusfraction;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Predicate;
import java.util.regex.*;
import java.util.stream.IntStream;

public class Solution {

    // Complete the plusMinus function below.
    static void plusMinus(int[] arr) {
        long positive = 0;
        long negative = 0;
        long zeroes = 0;

        if (!Objects.isNull(arr)) {
            positive = amountOf(arr, v -> Integer.signum(v) > 0);
            negative = amountOf(arr, v -> Integer.signum(v) < 0);
            zeroes = amountOf(arr, v -> Integer.signum(v) == 0);
        }

        outputResults(arr.length, positive, negative, zeroes);
    }

    private static final void outputResults(int arraySize, long positive, long negative, long zeroes) {
        double size = arraySize;
        System.out.printf("%.6f\n", positive / size);
        System.out.printf("%.6f\n", negative / size);
        System.out.printf("%.6f", zeroes / size);
    }
    private static final long amountOf(int[] arr, Predicate<Integer> predicate) {
        return IntStream.of(arr).boxed().filter(predicate).count();
    }

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int n = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        int[] arr = new int[n];

        String[] arrItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < n; i++) {
            int arrItem = Integer.parseInt(arrItems[i]);
            arr[i] = arrItem;
        }

        plusMinus(arr);

        scanner.close();
    }
}
