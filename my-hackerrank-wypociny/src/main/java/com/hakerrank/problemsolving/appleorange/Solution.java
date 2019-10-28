package com.hakerrank.problemsolving.appleorange;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {

    // Complete the countApplesAndOranges function below.
    static void countApplesAndOranges(int s, int t, int a, int b, int[] apples, int[] oranges) {
        final Domek domek = new Domek(s,t);
        //display apple hits
        System.out.println(domek.numberOfHits(a, apples));
        //display orange hits
        System.out.print(domek.numberOfHits(b, oranges));
    }

    private static class Domek{
        private final int start;
        private final int end;

        Domek(int start, int end) {
            this.start = start;
            this.end = end;
        }

        int numberOfHits(int origin, int[] offsets) {
            int hits = 0;

            if (!Objects.isNull(offsets)) {
                for (int value : offsets) {
                    if (wasHit(value + origin)) {
                        hits++;
                    }
                }
            }
            return hits;
        }
        private boolean wasHit(int pos) {
            return start <= pos && pos <= end;
        }
    }

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String[] st = scanner.nextLine().split(" ");

        int s = Integer.parseInt(st[0]);

        int t = Integer.parseInt(st[1]);

        String[] ab = scanner.nextLine().split(" ");

        int a = Integer.parseInt(ab[0]);

        int b = Integer.parseInt(ab[1]);

        String[] mn = scanner.nextLine().split(" ");

        int m = Integer.parseInt(mn[0]);

        int n = Integer.parseInt(mn[1]);

        int[] apples = new int[m];

        String[] applesItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < m; i++) {
            int applesItem = Integer.parseInt(applesItems[i]);
            apples[i] = applesItem;
        }

        int[] oranges = new int[n];

        String[] orangesItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < n; i++) {
            int orangesItem = Integer.parseInt(orangesItems[i]);
            oranges[i] = orangesItem;
        }

        countApplesAndOranges(s, t, a, b, apples, oranges);

        scanner.close();
    }
}

