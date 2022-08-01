package com.hakerrank.utopia;

public class AppendDelete {
    private static final String YES_VALUE = "Yes";
    private static final String NO_VALUE = "No";

    public static void main(String[] args) {
        System.out.println(appendAndDelete("y", "yu", 2));
    }

    public static String appendAndDelete(String s, String t, int k) {
        int sIdx = 0;
        char[] srcChars = s.toCharArray();
        char[] trgChars = t.toCharArray();
        int trgLen = trgChars.length;
        for (; sIdx < srcChars.length && sIdx < trgLen; sIdx++) {
            if (srcChars[sIdx] != trgChars[sIdx]) {
                sIdx = srcChars.length - sIdx;
                break;
            }
        }

        if (sIdx < trgLen) {
            sIdx += trgLen - sIdx;
        }
        return sIdx <= k ? YES_VALUE : NO_VALUE;
    }

}
