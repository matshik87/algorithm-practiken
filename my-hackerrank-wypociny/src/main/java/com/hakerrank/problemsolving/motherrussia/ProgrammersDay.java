package com.hakerrank.problemsolving.motherrussia;

public class ProgrammersDay {
    public static void main(String[] args) {
        System.out.print(programmerDay(2017));
    }

    private static final int TRAN_YEAR = 1918;
    private static final int FEBR_TRAN_START = 14;
    private static final int FEB_LEAP_YEAR = 29;
    private static final int FEB_YEAR = 28;
    private static final int PROGRAMMERS_DAY = 256;

    private static String programmerDay(int year) {
        boolean isLeapYear;
        int[] months = new int[]{31, 0, 31, 30, 31, 30, 31, 31};
        if (year == TRAN_YEAR) {
            months[1] = 15;
        } else if (year < TRAN_YEAR) {
            //Julian
            isLeapYear = isJulianLeapYear(year);
            months[1] = isLeapYear ? FEB_LEAP_YEAR : FEB_YEAR;
        } else {
            //Gregorian
            isLeapYear = isGregorianLeapYear(year);
            System.out.println(isLeapYear);
            months[1] = isLeapYear ? FEB_LEAP_YEAR : FEB_YEAR;
            System.out.println(months[1]);
        }
        int daysCounter = 0;
        int monthsCounter = 1;
        for (int i =0; i< months.length; i++) {
            daysCounter += months[i];
            monthsCounter++;
        }
        daysCounter = PROGRAMMERS_DAY -daysCounter;
        System.out.println(daysCounter);
        return String.format("%02d.%02d.%d", daysCounter, monthsCounter, year);
    }

    static boolean isGregorianLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    static boolean isJulianLeapYear(int year) {
        return year % 4 == 0;
    }
}
