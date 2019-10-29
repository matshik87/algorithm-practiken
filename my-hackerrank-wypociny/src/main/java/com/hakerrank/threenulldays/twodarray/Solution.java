package com.hakerrank.threenulldays.twodarray;

import java.util.Arrays;
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int[][] arr = new int[6][6];

            for (int i = 0; i < 6; i++) {
                String[] arrRowItems = scanner.nextLine().split(" ");
                scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

                for (int j = 0; j < 6; j++) {
                    int arrItem = Integer.parseInt(arrRowItems[j]);
                    arr[i][j] = arrItem;
                }
            }

            final int sizea = arr.length/2;
            final int sizeb = arr[0].length/2;
            int inter = 0;
            int[] result = new int[(sizea+1)*(sizeb+1)];
            for (int i = 0; i <=sizea; i++) {
                for (int j = 0; j <=sizeb; j++) {
                    result[inter] = arr[i][j] + arr[i][j+1] + arr[i][j+2] +
                            arr[i+1][j+1] +
                            arr[i+2][j] + arr[i+2][j+1] + arr[i+2][j+2];
                    inter++;
                }
            }
            Arrays.sort(result);
            System.out.println(result[inter-1]);
        }
    }
}
