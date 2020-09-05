package com.hakerrank.problemsolving.cloud;

public class CloudGame {
    public static void main(String[] args) {
        System.out.println(jumpingOnClouds(new int[]{1,1,1,0,1,1,0,0,0,0}, 3));
    }

    private static final int INITIAL_ENERGY = 100;

    static int jumpingOnClouds(int[] c, int k) {
        int energy = INITIAL_ENERGY;
        int position = 0;
        while (true) {
            if (position == 0 && energy != INITIAL_ENERGY) {
                break;
            }
            if (c[position] == 1) {
                energy -= 2;
            }
            position = (position + k) % c.length;
            energy--;
        }

        return energy;
    }
}
