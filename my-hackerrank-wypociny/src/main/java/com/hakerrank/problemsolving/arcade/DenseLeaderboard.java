package com.hakerrank.problemsolving.arcade;

public class DenseLeaderboard {
    public static void main(String[] args) {

    }

    static int[] climbingLeaderboard(int[] scores, int[] alice) {
        int[] positions = new int[alice.length];
        int[] pScores = new int[scores.length];
        pScores[0] = scores[0];

        int ptr = 0;
        for (int i = 1; i < scores.length; i++) {
            if(pScores[ptr] != scores[i]) {
                pScores[++ptr] = scores[i];
            }
        }

        int position = 1;
        int counter = 0;
        for (int i=alice.length-1; i>=0; i--) {
            while (counter < scores.length && alice[i] < pScores[counter]) {
                counter++;
                position++;
            }
            positions[i] = position;
        }
        return positions;
    }
}
