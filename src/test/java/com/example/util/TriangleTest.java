package com.example.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class TriangleTest {

    @ParameterizedTest(name = "Triangle test: {index} => a={0}, b={1}, c={2} -> {3}")
    @CsvFileSource(resources = "/triangle-tests.csv", numLinesToSkip = 1)
    void testTriangle(String aStr, String bStr, String cStr, String expected) {
        double a, b, c;
        try {
            a = Double.parseDouble(aStr);
        } catch (NumberFormatException ex) {
            a = Double.NaN;
        }
        try {
            b = Double.parseDouble(bStr);
        } catch (NumberFormatException ex) {
            b = Double.NaN;
        }
        try {
            c = Double.parseDouble(cStr);
        } catch (NumberFormatException ex) {
            c = Double.NaN;
        }

        TriangleType type = TriangleUtil.classify(a, b, c);
        assertEquals(expected, type.name());
    }
}
