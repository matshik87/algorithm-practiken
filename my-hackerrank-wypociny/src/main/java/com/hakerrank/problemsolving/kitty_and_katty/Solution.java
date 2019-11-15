package com.hakerrank.problemsolving.kitty_and_katty;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;
import java.util.stream.IntStream;

public class Solution {



    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int T = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int TItr = 0; TItr < T; TItr++) {
            int n = scanner.nextInt();
            scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");
        }

        scanner.close();
    }

    private static String getWinner(int containers) {
        int[] conts = IntStream.range(1,containers+1).toArray();
        int turn = 0;
        for (int i=1; i< containers; i++) {
            int value = conts[i-1]-conts[i];
            conts[i] = value;
            turn++;
        }

        String winner = null;
        switch(conts[containers] % 3) {
            case 0: winner = turn %2 == 0 ? "Kitty" : "Katty";
            break;
            case 1: winner = "Kitty";
            break;
            case 2: winner = "Katty";
            break;
        }

        return winner;
    }
}
