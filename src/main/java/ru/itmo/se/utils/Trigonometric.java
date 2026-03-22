package ru.itmo.se.utils;


public class Trigonometric {

    public static final double PI = 3.14159265358979323846;

    public static double cos(double x, double epsilon) {
        if (Double.isNaN(x) || Double.isInfinite(x)) {
            return Double.NaN;
        }

        x = x % (2 * PI);
        if (x > PI) {
            x -= 2 * PI;
        } else if (x < -PI) {
            x += 2 * PI;
        }

        double sum = 1.0;
        double term = 1.0;
        int n = 1;

        while (Math.abs(term) >= epsilon) {
            term = term * (-x * x) / ((2 * n - 1) * 2 * n);
            sum += term;
            n++;
        }
        return sum;
    }
}
