package com.example.util;

import java.time.DateTimeException;
import java.time.LocalDate;

public class NextDateUtil {

    public static String nextDate(int d, int m, int y) {
        // kiem tra nam nho hon 1 va lon hon 9999
        if (y < 1 || y > 9999) {
            throw new IllegalArgumentException("Year out of range: " + y);
        } // kiem tra thang nho hon 1 và lon hon 12
        if (m < 1 || m > 12) {
            throw new IllegalArgumentException("Month out of range: " + m);
        } // kiem tra ngay nho hon 1
        if (d < 1) {
            throw new IllegalArgumentException("Day out of range: " + d);
        }
        try {
            LocalDate date = LocalDate.of(y, m, d);
            LocalDate next = date.plusDays(1);
            return String.format("%d/%d/%d", next.getDayOfMonth(), next.getMonthValue(), next.getYear());
        } catch (DateTimeException ex) {
            throw new IllegalArgumentException("Invalid date: " + d + "/" + m + "/" + y, ex);
        }
    }
    // kiem tra nam nhuan
    public static boolean isLeapYear(int year) {
        return java.time.Year.isLeap(year);
    }
}
