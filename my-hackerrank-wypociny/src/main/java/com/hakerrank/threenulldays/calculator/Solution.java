package com.hakerrank.threenulldays.calculator;
import java.util.*;
import java.io.*;

final class Calculator {
    int power(int number, int power) {
        if (number < 0 || power < 0) {
            throw new IllegalArgumentException("n and p should be non-negative");
        }
        if(power == 0) {
            return 1;
        }
        return power(number, power-1) * number;
    }
}

public class Solution{

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while (t-- > 0) {

            int n = in.nextInt();
            int p = in.nextInt();
            Calculator myCalculator = new Calculator();
            try {
                int ans = myCalculator.power(n, p);
                System.out.println(ans);
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        in.close();
    }
}
