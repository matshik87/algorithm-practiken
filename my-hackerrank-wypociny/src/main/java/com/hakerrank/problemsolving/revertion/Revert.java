package com.hakerrank.problemsolving.revertion;

public class Revert {

    // Complete the permutationEquation function below.
    static int[] permutationEquation(int[] p) {
        int[] perm = new int[p.length+1];
        for (int i = 1; i<perm.length; i++) {
            perm[p[i-1]] = i;
        }

        int[] response = new int[p.length];
        for (int i = 1; i< perm.length; i++) {
            response[i-1]=perm[perm[i]];
        }

        return response;
    }


    public static void main(String[] args) {
        permutationEquation(new int[] {4,3,5,1,2});
    }

}
