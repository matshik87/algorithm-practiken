package com.hakerrank.problemsolving.hike;

public class Valleys {
    public static void main(String[] args) {

    }

    private static final char DOWN = 'D';
    static int countingValleys(int n, String s) {
        int level = 0;
        int valey = 0;
        for (int i = 0; i < s.length(); i++) {
            char move = s.charAt(i);
            if (s.charAt(i) == DOWN) {
                level--;
            } else {
                level++;
            }
            if (move != DOWN && level == 0) {
                valey++;
            }
        }
        return valey;
    }
}
