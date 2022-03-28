package com.hakerrank.problemsolving.array;

import java.util.HashMap;
import java.util.Map;

public class Equalizer {

    static int equalizeArray(int[] arr) {

        Map<Integer, Integer> bucket = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int value = arr[i];
            bucket.putIfAbsent(value, 0);
            bucket.computeIfPresent(value, (key, val) -> val + 1);
        }

        int max = bucket.values().stream().max(Integer::compareTo).get();

        return arr.length - max;
    }

    public static void main(String[] args) {

    }
}
