package com.hakerrank.threenulldays.runnigtime;

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
      try(Scanner scanner = new Scanner(System.in)) {
          final int tries = scanner.nextInt();
          for (int i =0; i< tries; i++) {
              int value = scanner.nextInt();
              System.out.println(isPrime(value));
          }
      }
    }

    static String isPrime(int nbr) {
        boolean result = true;

        for (int i = 1; i <= Math.sqrt(nbr); i++) {
            if(nbr % i == 0) {
                result = false;
            }
        }
        return result ? "Prime": "Not prime";
    }
}

