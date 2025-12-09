package com.example.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class NextDateTest {

    @ParameterizedTest(name = "NextDate test: {index} => {0}/{1}/{2} -> {3}")
    @CsvFileSource(resources = "/nextdate-tests.csv", numLinesToSkip = 1)
    void testNextDate(String dStr, String mStr, String yStr, String expected) {
        int d = Integer.parseInt(dStr);
        int m = Integer.parseInt(mStr);
        int y = Integer.parseInt(yStr);

        if ("INVALID".equals(expected)) {
            assertThrows(IllegalArgumentException.class, () -> NextDateUtil.nextDate(d, m, y));
        } else {
            String actual = NextDateUtil.nextDate(d, m, y);
            assertEquals(expected, actual);
        }
    }
}

