package com.hakerrank.stats.stat1;
import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Solution {
    //mean, median, mode
    public static void main(String[] args) {
       try (Scanner scn = new Scanner(System.in)) {
           final int size = scn.nextInt();
           final int[] numbers = new int[size];
           for (int i=0; i<size; i++) {
               numbers[i] = scn.nextInt();
           }
           Arrays.sort(numbers);
           mean(numbers, size);
           median(numbers, size);
           mode(numbers, size);
       }
    }

    static void mean(int[] array, int size) {
        int sum = 0;

        for(int i = 0; i< size; i++) {
            sum += array[i];
        }

        System.out.println(sum/(double)size);
    }

    static void median(int[] array, int size) {
        double median;
        int idx = size / 2;
        if (size % 2 == 0) {
            median = (array[idx-1] + array[idx])/2.0;
        } else {
            median = array[idx];
        }

        System.out.println(median);
    }

    static void mode(int[] array, int size) {
        Map<Integer, Integer> map = new TreeMap<>();
        int val = -1;
        double mode = -1;
        for(int i = 0; i< size; i++) {
           map.putIfAbsent(array[i], 0);
           map.computeIfPresent(array[i], (key, value) -> 1 + value);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (val < entry.getValue()) {
                val = entry.getValue();
                mode = entry.getKey();
            }
        }

        System.out.println(new BigDecimal(mode).setScale(1, RoundingMode.HALF_DOWN));
    }
}

