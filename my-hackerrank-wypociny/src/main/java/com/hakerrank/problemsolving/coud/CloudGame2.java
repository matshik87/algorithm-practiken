package com.hakerrank.problemsolving.coud;

public class CloudGame2 {
    private static final int MAX_JUMP = 2;
    private static final int SAFE_CLOUD_SIGN = 0;
    static int jumpingOnClouds(int[] c) {
        int jumps = 0;
        int idx = 0;
        while (idx < c.length) {
            if (idx + 2 < c.length && c[idx+2] == SAFE_CLOUD_SIGN) {
                idx += MAX_JUMP;
                jumps++;
            } else if (idx + 1 < c.length && c[idx + 1] == SAFE_CLOUD_SIGN) {
                jumps++;
                idx++;
            } else {
                idx++;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {
        System.out.println(jumpingOnClouds(new int[]{0, 1, 0, 0, 0, 1, 0})); //3
    }
}
