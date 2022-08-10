package com.hakerrank.time;

public class Timen {
    private static final String[] hours = new String[]{"twelve", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven"};
    private static final String[] minutesSpecial = new String[]{"o' clock", "one minute", "two minutes", "three minutes", "four minutes", "five minutes", "six minutes",
            "seven minutes", "eight minutes", "nine minutes", "ten minutes", "eleven minutes", "twelve minutes", "thirteen minutes", "fourteen minutes", "quarter",
            "sixteen minutes", "seventeen minutes", "eighteen minutes", "nineteen minutes", "twenty minutes", "twenty one minutes", "twenty two minutes",
            "twenty three minutes", "twenty four minutes", "twenty five minutes",
            "twenty six minutes", "twenty seven minutes", "twenty eight minutes", "twenty nine minutes", "half"};

    public static String timeInWords(int h, int m) {
        String hourStr = hours[h % 12];
        if (m == 0) {
            String minStr = minutesSpecial[m];
            return String.format("%s %s", hourStr, minStr);
        } else if (m <= 30) {
            String minStr = minutesSpecial[m];
            return String.format("%s past %s", minStr, hourStr);
        } else {
            String minStr = minutesSpecial[60 - m];
            return String.format("%s to %s", minStr, hours[h + 1]);
        }
    }

    public static void main(String[] args) {
        System.out.println(timeInWords(5, 15));
    }
}
