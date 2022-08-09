package com.hakerrank.encrypt;

public class Encyption {
    public static String encryption(String s) {
        char[] items = s.replace(" ", "").toCharArray();

        int spaces = s.length() - items.length;
        int x = (int) Math.floor(Math.sqrt(items.length));
        int y = (int) Math.ceil(Math.sqrt(items.length));
        String encodedString = "";
        for (int i = 0; i < y; i++) {
            for (int j = 0; j < x; j++) {
                int idx = (i+ j*x);
//                if (idx < items.length) {
                    encodedString += items[idx% items.length];
//                }
            }
            if(i + 1 < y) {
                encodedString += ' ';
            }
        }
        return encodedString;
    }

    public static void main(String[] args) {
        System.out.println(encryption("chillout"));
    }
}
