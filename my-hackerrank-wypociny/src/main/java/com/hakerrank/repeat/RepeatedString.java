package com.hakerrank.repeat;

public class RepeatedString {
    public static long repeatedString(String s, long n) {
        if (s.length() == 0) {
            return 0;
        }

        int partLength = s.length();
        int fullParts = 0;
        int partialParts = 0;
        long parts = n / partLength;
        int remains = (int) (n % partLength);
        String substring = s.substring(0, remains);
        int partialLength = substring.length();
        for (int i=0; i< partLength; i++) {
            if (s.charAt(i) == 'a') {
                fullParts++;
                if (i < partialLength) {
                    partialParts++;
                }
            }
        }

        return parts * fullParts + partialParts;
    }
    public static void main(String[] args) {
        repeatedString("epsxyyflvrrrxzvnoenvpegvuonodjoxfwdmcvwctmekpsnamchznsoxaklzjgrqruyzavshfbmuhdwwmpbkwcuomqhiyvuztwvq", 549382313570L);
    }
}
