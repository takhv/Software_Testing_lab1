package com.softwaretesting.trigonometry;

public class Tan {

    public static double tan(double x, int terms) {

        if (terms <= 0) {
            throw new IllegalArgumentException("должно быть больше 0 членов ряда");
        }

        if (Math.abs(x) >= Math.PI / 2) {
            throw new IllegalArgumentException("ряд расходится");
        }

        double result = 0.0;

        double x1 = x;
        double x3 = Math.pow(x, 3) / 3.0;
        double x5 = 2 * Math.pow(x, 5) / 15.0;
        double x7 = 17 * Math.pow(x, 7) / 315.0;
        double x9 = 62 * Math.pow(x, 9) / 2835.0;

        if (terms >= 1) result += x1;
        if (terms >= 2) result += x3;
        if (terms >= 3) result += x5;
        if (terms >= 4) result += x7;
        if (terms >= 5) result += x9;

        return result;
    }
}
