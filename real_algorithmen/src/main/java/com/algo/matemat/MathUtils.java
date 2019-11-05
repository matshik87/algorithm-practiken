package com.algo.matemat;

public class MathUtils {
    public static int lowestComonMultiplier(int val1, int val2) {
        return val1 * (val2/greatestCommonDivider(val1, val2));
    }

    public static int greatestCommonDivider(int val1, int val2) {
        if (val1 == 0) {
            return val2;
        }

        return greatestCommonDivider(val2%val1, val1);
    }

    public static int lcm(int[] args) {
        int result = lowestComonMultiplier(args[0], args[1]);
        for (int i=1; i< args.length; i++) {
            result = lowestComonMultiplier(result,args[i]);
        }
            return result;
}
}
