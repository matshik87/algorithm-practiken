package com.hakerrank.threenulldays.string;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) throws Exception {
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in))) {
            int times = Integer.parseInt(bufferedReader.readLine());
            for (int i = 0; i < times; i++) {
                process(bufferedReader.readLine());
            }
        }
    }

    private static void process(String string) {
        int size = string.length();
        for(int i =0; i < size; i+=2) {
            System.out.print(string.charAt(i));
        }
        System.out.print(" ");
        for(int i =1; i < size; i+=2) {
            System.out.print(string.charAt(i));
        }
        System.out.println();
    }
}
