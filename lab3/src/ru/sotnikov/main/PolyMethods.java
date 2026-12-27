package ru.sotnikov.main;

import ru.sotnikov.math.Fraction;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

/**
 * Методы полиморфизма (Задание 5) и вспомогательные методы (Задание 7.3).
 */
public final class PolyMethods {

    private PolyMethods() {
    }

    /**
     * Задание 5.1 — сумма произвольного набора Number в double.
     */
    public static double sum(Number... values) {
        double result = 0.0;
        if (values == null) return result;
        for (Number n : values) {
            if (n != null) {
                result += n.doubleValue();
            }
        }
        return result;
    }

    /**
     * Задание 7.3 — возведение X в степень Y.
     * Используются короткие имена статических методов (parseInt, pow).
     */
    public static double power(String xStr, String yStr) {
        int x = parseInt(xStr.trim());
        int y = parseInt(yStr.trim());
        return pow(x, y);
    }

    /** Удобный вывод суммы с подписью */
    public static void printSum(String title, Number... values) {
        System.out.print(title + " = ");
        for (int i = 0; i < values.length; i++) {
            if (i > 0) System.out.print(" + ");
            System.out.print(values[i]);
        }
        System.out.println(" = " + sum(values));
    }
}
