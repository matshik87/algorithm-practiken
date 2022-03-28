package com.hakerrank;

import java.time.LocalDate;
import java.time.Period;

public class LibraryFine {

    public static void main(String[] args) {
        System.out.println(fine(5,5, 2014, 23,2,2014));
    }

    private static final int GENERAL_FINE = 0;
    private static final int WITHIN_YEAR_DAYS_FINE = 15;
    private static final int WITHIN_YEAR_MONTHS_FINE = 500;
    private static final int AFTER_YEAR = 10000;

    static int fine(int d1, int m1, int y1, int d2, int m2, int y2) {
        LocalDate returned = LocalDate.of(y1, m1, d1);
        LocalDate dateDue = LocalDate.of(y2, m2, d2);

        int fine = GENERAL_FINE;
        if (returned.isAfter(dateDue)) {
            if (y1 == y2) {
                int fineBase = 0;
                int amount = 0;
                if (m1 == m2) {
                    fineBase = WITHIN_YEAR_DAYS_FINE;
                    amount = Period.between(dateDue, returned).getDays();
                } else {
                    fineBase = WITHIN_YEAR_MONTHS_FINE;
                    amount = m1 - m2;
                }
                fine = fineBase * amount;
            } else {
                fine = AFTER_YEAR;
            }
        }

        return fine;
    }

}
