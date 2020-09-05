package com.hakerrank.problemsolving.array;

public class Absolut {
    public static void main(String[] args){

    }

    public static int pickingNumbers(int[] a) {
        int[] tmp = new int[101];
        for (int i = 0; i < a.length; i++) {
            tmp[a[i]]++;
        }

        int max = 0;
        for(int j=1; j< tmp.length-1; j++) {
            if (tmp[j] == 0) continue;
            int value = tmp[j] + tmp[j+1];
            if (max < value) {
                max = value;
            }
        }
        return max;
    }
}
