package com.hakerrank.problemsolving.gardening;

public class UtopianTree {
    static int utopianTree(int n) {
        int t = 1;

        while (n > 0) {
            if (n%2 == 0) {
                t +=1;
            } else {
                t*=2;
            }
        }

        return t;
    }
}
