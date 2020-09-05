package com.hakerrank.problemsolving.pdf;

public class FakePdf {
    public static void main(String[] args) {
        System.out.print(97 - 'a');
    }

    static int designerPdfViewer(int[] h, String word) {
        int start = 'a';
        int maxHeight = 0;
        int length = word.length();
        for (int i = 0; i < length; i++) {
            int pos = word.charAt(i) - start;
            if (maxHeight < h[pos]) {
                maxHeight = h[pos];
            }
        }

        return maxHeight * length;
    }
}
