package com.algo.matemat;

public class Primes {
    public static void primes(int n) {
        //print if divisible by 2
        while (n%2 == 0) {
            System.out.print("2 ");
            n/=2;
        }

        //if divisible by 3 and so one +2
        for (int i=3; i<Math.sqrt(n); i+=2) {
            while (n%i == 0) {
                System.out.print(i+" ");
                n/=i;
            }
        }

        //if number is greater that two, print it
        if (n > 2) {
            System.out.print(n);
        }
    }

    public static void main(String[] args) {
        primes(315);
    }
}
