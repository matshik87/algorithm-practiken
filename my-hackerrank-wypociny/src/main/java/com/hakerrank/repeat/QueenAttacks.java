package com.hakerrank.repeat;

import java.util.List;

public class QueenAttacks {
    /*
     * Complete the 'queensAttack' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER n - board
     *  2. INTEGER k - obstacles
     *  3. INTEGER r_q
     *  4. INTEGER c_q
     *  5. 2D_INTEGER_ARRAY obstacles

5 5
4 2
2 3
     */

    public static int queensAttack(int n, int k, int r_q, int c_q, List<List<Integer>> obstacles) {
        // Write your code here
        int squaresToAttack = 0;
        int moveLeftR = -1;
        int moveLeftC = -1;

        for (int i = 0; i < k; i++) {
            int r = obstacles.get(i).get(0);
            int c = obstacles.get(i).get(1);

        }
        //move left
        return squaresToAttack;
    }


    public static void main(String[] args) {

    }
}
