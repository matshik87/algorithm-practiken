package com.hakerrank.stats.stat1.weightedmean;

import java.io.*;
import java.util.*;

public class Solution {
//ilosc elementow - n
    //elementy tablicy
    //tablica wag
    //zaokraglenie do 1 miejsca po przecinku
    public static void main(String[] args) {
        try(Scanner scn = new Scanner(System.in)) {
            final int size = scn.nextInt();
            final int[] items = new int[size];
            final int[] weights = new int[size];

            for(int i=0; i<size; i++) {
                items[i] = scn.nextInt();
            }

            for(int i=0; i<size; i++) {
                weights[i] = scn.nextInt();
            }
            calculateWeightedMean(items, weights, size);
        }
    }

    static void calculateWeightedMean(int[] items, int[] weights, int size) {
        int divisor = 0;
        int dividend = 0;

        for(int i=0; i<size; i++) {
            divisor += items[i] * weights[i];
            dividend += weights[i];
        }

        System.out.printf("%.1f\n", divisor/(double)dividend);
    }
}

