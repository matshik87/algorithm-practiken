package com.hakerrank.problemsolving.staircase;
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {

    // Complete the staircase function below.
    static void staircase(int n) {
        if (n < 0) {
            return;
        }

        int spaces = n;
        StringBuilder sb = new StringBuilder();
        while (spaces-- > 0) {
            for (int i = 1; i<= n; i++) {
                if (spaces >= i) {
                    sb.append(" ");
                } else {
                    sb.append("#");
                }
            }

            if (spaces > 0) {
                sb.append("\n");
            }
            System.out.print(sb.toString());
            sb.setLength(0);
        }
    }

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int n = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        staircase(n);

        scanner.close();
    }
}
