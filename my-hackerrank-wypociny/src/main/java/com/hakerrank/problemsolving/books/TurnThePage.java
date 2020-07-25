package com.hakerrank.problemsolving.books;

public class TurnThePage {
    public static void main(String[] args) {
        System.out.print(pageCount(6,2));
    }

    /**
     * Cos tam.
     *
     * @param n total pages number
     * @param p required page
     * @return
     */
    static int pageCount(int n, int p) {
        return Math.min(p/2, n/2 -p/2);
    }
}
