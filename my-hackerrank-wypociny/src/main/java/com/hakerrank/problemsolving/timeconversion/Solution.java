package com.hakerrank.problemsolving.timeconversion;

import java.io.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;

public class Solution {

    /*
     * Complete the timeConversion function below.
     */
    static String timeConversion(String s) {
        //07:05:45PM 19:04:45
        String sign = extractSign(s);
        String base = s.substring(2,s.length()-2);
        int hour = extractHour(s, sign);
        return String.format("%02d%s", hour, base);
    }

    private static int extractHour(String input, String sign) {
        int hour = Integer.parseInt(input.substring(0,2));
        if ("PM".equals(sign)) {
            return hour == 12 ? hour : hour + 12;
        } else {
            return hour == 12 ? 0 : hour;
        }
    }

    private static String extractSign(String value) {
        return value.substring(value.length() - 2);
    }

    private static final Scanner scan = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String s = scan.nextLine();

        String result = timeConversion(s);

        bw.write(result);
        bw.newLine();

        bw.close();
    }
}
