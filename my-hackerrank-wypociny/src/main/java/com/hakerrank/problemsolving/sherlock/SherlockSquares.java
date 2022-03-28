package com.hakerrank.problemsolving.sherlock;

public class SherlockSquares {

    public static void main(String[] args) {
        System.out.println(squares(17, 24));
    }

    static int squares(int a, int b) {
        return (int) (Math.floor(Math.sqrt(b)) - Math.ceil(Math.sqrt(a)) + 1);
    }
}
