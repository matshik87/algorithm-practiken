package com.hakerrank.sorting;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class QuickSorten {
    public static List<Integer> quickSort(List<Integer> arr) {
        if (arr.size() <= 1) {
            return arr;
        }
        int pivot = arr.get(0);
        List<Integer> left = quickSort(arr.subList(1, arr.size()).stream().filter(i -> i <= pivot).collect(Collectors.toList()));
        List<Integer> right = quickSort(arr.subList(1, arr.size()).stream().filter(i -> i > pivot).collect(Collectors.toList()));
        List<Integer> newList = new LinkedList<>(left);
        newList.add(pivot);
        newList.addAll(right);
        return newList;
    }

    public static void main(String[] args) {
        System.out.println(quickSort(Arrays.asList(4, 5, 3, 7, 2)));
    }
}
