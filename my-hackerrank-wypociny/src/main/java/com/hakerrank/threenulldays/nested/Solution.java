package com.hakerrank.threenulldays.nested;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        //data oddania 9 6 2015
        //data pobrania ten sam format - day month year
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d M y");
        try (Scanner scn = new Scanner(System.in)) {
            LocalDate returned = LocalDate.parse(scn.nextLine(), formatter);
            LocalDate dueTill = LocalDate.parse(scn.nextLine(), formatter);
            System.out.println(fine(dueTill, returned));
        }
    }

    static int fine(LocalDate expected, LocalDate returned) {
        int fine = 0;
        if (returned.isAfter(expected)) {
            if (expected.getYear() == returned.getYear()) {
                if (expected.getMonth() == returned.getMonth()) {
                    fine = 15 * Period.between(expected, returned).getDays();
                } else {
                    fine = 500 * Period.between(expected, returned).getMonths();
                }
            } else {
                fine = 10000;
            }
        }

        return fine;
    }
}

//    If the book is returned on or before the expected return date, no fine will be charged (i.e.:
//        .
//        If the book is returned after the expected return day but still within the same calendar month and year as the expected return date,
//        .
//        If the book is returned after the expected return month but still within the same calendar year as the expected return date, the
//        .
//        If the book is returned after the calendar year in which it was expected, there is a fixed fine of
//        .

