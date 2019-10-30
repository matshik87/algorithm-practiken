package com.hakerrank.problemsolving.strangegame;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {

    // Complete the beautifulDays function below.
    static int beautifulDays(int i, int j, int k) {
        int times = 0;

        while (i != (j + 1)) {
            System.out.println(i+" : "+ getReverse(i));
            if ((Math.abs(i - getReverse(i))) % k == 0) {
                times++;
            }
            i++;
        }
        return times;
    }

    static int getReverse(int number) {
        int result = 0;
        int pos = digits(number)-1;
        int base = 10;
        while (number > 0) {
            int mod = number % base;
            number /= base;
            result += mod * pow(base,pos--);
        }
        return result;
    }

    static int digits(int number) {
        int size =0;
        while(number > 0) {
            number/=10;
            size++;
        }

        return size == -1 ? 0 : size;
    }
    static int pow(int number, int modifier) {
        if (modifier <= 0) {
            return 1;
        }
        int result = number;
        while (modifier > 1) {
            result *= number;
            modifier--;
        }

        return result;
    }

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] ijk = scanner.nextLine().split(" ");

        int i = Integer.parseInt(ijk[0]);

        int j = Integer.parseInt(ijk[1]);

        int k = Integer.parseInt(ijk[2]);

        int result = beautifulDays(i, j, k);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedWriter.close();

        scanner.close();
    }
}
