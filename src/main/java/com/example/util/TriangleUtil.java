package com.example.util;

public class TriangleUtil {

    private static final double EPS = 1e-9;

    /**
     * phan loai tam giac theo ba canh (double).
     * tra ve hang so TriangleType .
     */
    public static TriangleType classify(double a, double b, double c) {
        // xac thuc so
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isNaN(c) ||
            Double.isInfinite(a) || Double.isInfinite(b) || Double.isInfinite(c)) {
            return TriangleType.INVALID;
        }

        // kiem tra neu vi pham tra ve INVALID
        if (a <= 0.0 + EPS || b <= 0.0 + EPS || c <= 0.0 + EPS) {
            return TriangleType.INVALID;
        }

        // kiem tra va sap xep 3 canh theo thu tu tang dan
        double x = a, y = b, z = c;
        if (x > y) { double t = x; x = y; y = t; }
        if (y > z) { double t = y; y = z; z = t; }
        if (x > y) { double t = x; x = y; y = t; }

        // kiem tra x + y > z thi k phai la tam giac
        if (x + y + EPS < z) {
            return TriangleType.NOT_TRIANGLE;
        }
        if (Math.abs(x + y - z) <= EPS) {
            return TriangleType.NOT_TRIANGLE;
        }

        boolean allEqual = nearlyEqual(x, y) && nearlyEqual(y, z);
        if (allEqual) return TriangleType.EQUILATERAL;

        boolean twoEqual = nearlyEqual(x, y) || nearlyEqual(y, z) || nearlyEqual(x, z);

        boolean isRight = isRightAngled(x, y, z);

        if (isRight && twoEqual) return TriangleType.RIGHT_ISOSCELES;
        if (isRight) return TriangleType.RIGHT;
        if (twoEqual) return TriangleType.ISOSCELES;
        return TriangleType.SCALENE;
    }

    private static boolean nearlyEqual(double u, double v) {
        return Math.abs(u - v) <= EPS * Math.max(1.0, Math.max(Math.abs(u), Math.abs(v)));
    }

    private static boolean isRightAngled(double x, double y, double z) {
        //kiem tra tam giac vuong
        double lhs = x * x + y * y;
        double rhs = z * z;
        return Math.abs(lhs - rhs) <= 1e-7 * Math.max(1.0, Math.max(Math.abs(lhs), Math.abs(rhs)));
    }
}
