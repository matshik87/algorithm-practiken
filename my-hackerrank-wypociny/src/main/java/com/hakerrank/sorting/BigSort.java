package com.hakerrank.sorting;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BigSort {
    public static List<String> bigSorting(List<String> unsorted) {
        if (unsorted == null || unsorted.size() == 1) {
            return unsorted;
        }
        return sort(unsorted);
    }

    static List<String> sort(List<String> items) {
        if (items.size() < 1) {
            return items;
        }

        int pivot = items.size() / 2;
        List<String> leftPart = items.subList(0, pivot);
        List<String> rightPart = items.subList(pivot, items.size());
        leftPart = sort(leftPart);
        rightPart = sort(rightPart);

        int leftIdx = 0, rightIdx = 0;
        List<String> newList = new ArrayList<>();
        boolean leftHasElements = leftIdx < leftPart.size();
        boolean rightHasElements = rightIdx < rightPart.size();

        while (leftHasElements || rightHasElements) {
            if (leftHasElements && rightHasElements) {
                String leftItem = leftPart.get(leftIdx);
                String rightItem = rightPart.get(rightIdx);
                if (leftItem.compareTo(rightItem) <= 0) {
                    newList.add(leftPart.get(leftIdx++));
                } else {
                    newList.add(rightPart.get(rightIdx++));
                }
            } else if (leftHasElements) {
                newList.add(leftPart.get(leftIdx++));
            } else if (rightHasElements) {
                newList.add(rightPart.get(rightIdx++));
            }
            leftHasElements = leftIdx < leftPart.size();
            rightHasElements = rightIdx < rightPart.size();
        }

        return newList;
    }

    public static void main(String[] args) {
//        System.out.println("150".compareToIgnoreCase("3"));
        System.out.println(bigSorting(new ArrayList<>(Arrays.asList("1", "200", "150", "3"))));
    }
}
