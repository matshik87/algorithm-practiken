package com.hakerrank.problemsolving.divisoren;

public class Divisor {
    // Complete the findDigits function below.
    static int findDigits(int n) {
        int remaining = n;
        int numbers = 0;
        while (remaining > 0) {
            int digit = remaining % 10;
            remaining /= 10;
            if (digit != 0 && n % digit == 0) {
                numbers++;
            }
        }

        return numbers;
    }

    public static void main(String[] args) {
        System.out.println(findDigits(1012));
    }
}
