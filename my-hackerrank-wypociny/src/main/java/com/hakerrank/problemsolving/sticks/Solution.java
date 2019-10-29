package com.hakerrank.problemsolving.sticks;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {
//    https://www.hackerrank.com/challenges/cut-the-sticks/problem
    // Complete the cutTheSticks function below.
    static int[] cutTheSticks(int[] arr) {
        int size = max(arr)/ min(arr);
        int[] list = new int[size];
        list[0] = arr.length;
        int sticks = 0;
        int pos = 0;
        while((sticks = atOne(arr)) > 1) {
            int min = min(arr);
            for (int i=0; i< arr.length; i++) {
                if (arr[i] >= min) {
                    arr[i]-= min;
                }
            }
            list[pos++] = sticks;
        }
        list[pos] = sticks;
        return list;
    }

    static int min(int[] arr) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i< arr.length; i++) {
            if (arr[i] != 0 &&  min > arr[i]) {
                min = arr[i];
            }
        }

        return min;
    }

    static int max(int[] arr) {
        int max = arr[0];
        for (int i = 1; i< arr.length; i++) {
            if (arr[i] != 0 &&  max < arr[i]) {
                max = arr[i];
            }
        }

        return max;
    }

    static int atOne(int[] arr) {
        int result = 0;
        for (int i = 0; i< arr.length; i++) {
            if (arr[i] > 0) {
                result++;
            }
        }
        return result;
    }

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        int[] arr = new int[n];

        String[] arrItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < n; i++) {
            int arrItem = Integer.parseInt(arrItems[i]);
            arr[i] = arrItem;
        }

        int[] result = cutTheSticks(arr);

        for (int i = 0; i < result.length; i++) {
            bufferedWriter.write(String.valueOf(result[i]));

            if (i != result.length - 1) {
                bufferedWriter.write("\n");
            }
        }

        bufferedWriter.newLine();

        bufferedWriter.close();

        scanner.close();
    }
}
