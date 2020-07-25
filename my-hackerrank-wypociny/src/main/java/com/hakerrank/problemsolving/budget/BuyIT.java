package com.hakerrank.problemsolving.budget;

import java.util.Arrays;
import java.util.Comparator;

public class BuyIT {
    public static void main(String[] args) {

    }

    /**
     * Budget.
     * @param keyboards array
     * @param drives array
     * @param b budget
     * @return total amount to be spent
     */
    static int getMoneySpent(int[] keyboards, int[] drives, int b) {
        int toBeSpent = -1;
        sortDesc(keyboards);
        sortAsc(drives);

        for (int i =0, j =0; i < keyboards.length; i++) {
            for(; j< drives.length; j++) {
                int value = keyboards[i] + drives[j];
                if(value <= b && toBeSpent < value) {
                    toBeSpent = value;
                }
            }
        }
        return toBeSpent;
    }

    static void sortDesc(int[] arr) {
        for (int i=1; i <arr.length; i++) {
            for (int j = i-1; j >= 0 && arr[j] < arr[i]; j--) {
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
    }

    static void sortAsc(int[] arr) {
        Arrays.sort(arr);
    }
}
