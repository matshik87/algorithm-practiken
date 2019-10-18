package com.hakerrank.problemsolving.meat;
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

public class Solution {

    // Complete the solve function below.
    static void solve(double meal_cost, int tip_percent, int tax_percent) {
        BigDecimal price = BigDecimal.valueOf(meal_cost).round(MathContext.DECIMAL64);
        double tip = (tip_percent/100d);
        double tax = (tax_percent/100d);
        price = price.add(price.multiply(BigDecimal.valueOf(tip))).add(price.multiply(BigDecimal.valueOf(tax)));
        System.out.println(price.setScale(0, RoundingMode.HALF_UP));
    }

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        double meat = 12.00d;
        int tip = 20;
        int tax = 10;
        solve(meat, tip, tax);
//        double meal_cost = scanner.nextDouble();
//        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");
//
//        int tip_percent = scanner.nextInt();
//        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");
//
//        int tax_percent = scanner.nextInt();
//        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");
//
//        solve(meal_cost, tip_percent, tax_percent);
//
//        scanner.close();
    }
}
