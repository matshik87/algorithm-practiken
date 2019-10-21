package com.hakerrank.problemsolving.birthchoco;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class Solution {

    // Complete the birthday function below.
    static int birthday(List<Integer> s, int d, int m) {
        int combinations = 0;

        if (d < 1 || d > 31) {
            return combinations;
        }

        if (m < 1 || m >12) {
            return combinations;
        }

        if (!Objects.isNull(s) && !s.isEmpty()) {
            for (int i = s.size() -1 ; i>=0; i--) {
                if (meetsRequirement(i, s,d,m)) {
                    combinations++;
                }
            }
        }

        return combinations;
    }

    static boolean meetsRequirement(int start, List<Integer> ars, int d, int m) {
        return meetsRequirement(start, ars, d, m ,0);
    }

    //length = m, sum = days
    static boolean meetsRequirement(int pos, List<Integer> ars, int d, int m, int sum) {
        if (m == 0 && sum == d) {
            return true;
        }

        if (sum > d) {
            return false;
        }

        if (pos < 0) {
            return false;
        }

        int value = ars.get(pos);
        sum += value;

        return meetsRequirement(pos - 1,ars, d, m - 1, sum);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> s = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        String[] dm = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int d = Integer.parseInt(dm[0]);

        int m = Integer.parseInt(dm[1]);

        int result = birthday(s, d, m);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

