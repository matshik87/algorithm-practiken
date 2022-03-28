package com.hakerrank.problemsolving;

public class ConvertString {
    private static final String YES = "Yes";
    private static final String NO = "No";

    static String appendAndDelete(String s, String t, int k) {
        int common = 0;
        int a = 0;
        int b = 0;

        for (int i = 0; i < Math.min(s.length(), t.length()); i++) {
            if (s.charAt(a) == t.charAt(b)) {
                common++;
            } else {
                break;
            }
        }

        return k - (s.length() - common) >= t.length() - common ? YES : NO;
    }

    public static void main(String[] args) {
        System.out.println(appendAndDelete("aba", "aba", 7));
    }
}
