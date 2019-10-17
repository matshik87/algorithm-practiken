package com.hakerrank.problemsolving.minmax;
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;
import java.util.stream.IntStream;

public class Solution {

    // Complete the miniMaxSum function below.
    static void miniMaxSum(int[] arr) {
        long min = 0;
        long max = 0;

        if (!Objects.isNull(arr)) {

            long sum = IntStream.of(arr).boxed().map(Integer::longValue).reduce(0L, (a,b) -> a+b);
            min = sum;
            final int size = arr.length;
            for (int i = 0; i < size; i++) {
                long value = sum - arr[i];
                if(value < min) {
                    min = value;
                }
                if (value > max) {
                    max = value;
                }
            }
        }
        System.out.printf("%d %d", min, max);
    }

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int[] arr = new int[5];

        String[] arrItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < 5; i++) {
            int arrItem = Integer.parseInt(arrItems[i]);
            arr[i] = arrItem;
        }
        miniMaxSum(arr);

        scanner.close();
    }
}
