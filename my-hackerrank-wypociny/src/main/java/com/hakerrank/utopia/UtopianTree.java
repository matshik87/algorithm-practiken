package com.hakerrank.utopia;

public class UtopianTree {
    public static void main(String[] args) {
        Result result = new Result();
        System.out.println(result.utopianTree(5));
        System.out.println(result.utopianTree(4));
    }
}

class Result {

    public int utopianTree(int n) {
        int result = 0;
        for (int cycle = 0; cycle <= n; cycle++) {
            if (cycle % 2 == 0) {
                result += 1;
            } else {
                result *= 2;
            }
        }
        return result;
    }

}


