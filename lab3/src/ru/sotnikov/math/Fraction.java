package ru.sotnikov.math;

/**
 * Неизменяемая дробь (Задание 1.4, 3.1, 4.2, 6.1, 8.3).
 * - final-класс, поля final
 * - знаменатель всегда > 0
 * - подтип Number
 * - equals/hashCode по числителю и знаменателю
 * - Cloneable
 */
public final class Fraction extends Number implements Cloneable {

    private final int numerator;
    private final int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть 0");
        }
        // минус переносим в числитель
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        int g = gcd(Math.abs(numerator), denominator);
        this.numerator = numerator / g;
        this.denominator = denominator / g;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a == 0 ? 1 : a;
    }

    // ===== Number =====
    @Override
    public int intValue() {
        return numerator / denominator;
    }

    @Override
    public long longValue() {
        return (long) numerator / denominator;
    }

    @Override
    public float floatValue() {
        return (float) numerator / denominator;
    }

    @Override
    public double doubleValue() {
        return (double) numerator / denominator;
    }

    // ===== операции (возвращают новые объекты) =====
    public Fraction add(Fraction other) {
        int num = this.numerator * other.denominator + other.numerator * this.denominator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);
    }

    public Fraction subtract(Fraction other) {
        int num = this.numerator * other.denominator - other.numerator * this.denominator;
        int den = this.denominator * other.denominator;
        return new Fraction(num, den);
    }

    public Fraction multiply(Fraction other) {
        return new Fraction(this.numerator * other.numerator,
                this.denominator * other.denominator);
    }

    public Fraction divide(Fraction other) {
        if (other.numerator == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return new Fraction(this.numerator * other.denominator,
                this.denominator * other.numerator);
    }

    public Fraction add(int n) {
        return add(new Fraction(n, 1));
    }

    public Fraction subtract(int n) {
        return subtract(new Fraction(n, 1));
    }

    public Fraction multiply(int n) {
        return multiply(new Fraction(n, 1));
    }

    public Fraction divide(int n) {
        if (n == 0) throw new ArithmeticException("Деление на ноль");
        return divide(new Fraction(n, 1));
    }

    // ===== equals / hashCode (Задание 6.1) =====
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fraction f = (Fraction) obj;
        return numerator == f.numerator && denominator == f.denominator;
    }

    @Override
    public int hashCode() {
        return 31 * numerator + denominator;
    }

    // ===== Cloneable (Задание 8.3) =====
    @Override
    public Fraction clone() {
        try {
            return (Fraction) super.clone();
        } catch (CloneNotSupportedException e) {
            // не должно произойти, т.к. реализуем Cloneable
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
