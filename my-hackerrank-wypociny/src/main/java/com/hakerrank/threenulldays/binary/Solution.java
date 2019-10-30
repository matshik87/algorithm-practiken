package com.hakerrank.threenulldays.binary;

public class Solution {
    public static void main(String[] args) {
        System.out.println(consecutiveOnes(5));
    }

    private static int consecutiveOnes(int value) {
        int counter = 1;
        int passedby = 0;
        while (value > 0) {
            int reminder = value % 2;
            value >>=1;

            if(reminder == 1) {
                passedby ++;
                if (passedby >= counter) {
                    counter = passedby;
                }
            } else {
                passedby = 0;
            }
        }
        return counter;
    }
}
