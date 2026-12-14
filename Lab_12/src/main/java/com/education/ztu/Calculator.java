package com.education.ztu;

/**
 * Калькулятор з методами, що генерують винятки на некоректних аргументах.
 */
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    /** @throws ArithmeticException при переповненні int */
    public int multiply(int a, int b) {
        return Math.multiplyExact(a, b);
    }

    /** @throws ArithmeticException при діленні на нуль */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль");
        }
        return a / b;
    }

    /** @throws IllegalArgumentException для від'ємного числа */
    public double sqrt(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("Корінь з від'ємного числа: " + x);
        }
        return Math.sqrt(x);
    }

    /** @throws IllegalArgumentException якщо n &lt; 0 або n &gt; 20 (переповнення long) */
    public long factorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("n має бути в межах 0..20, отримано " + n);
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** Середнє значення; для порожнього масиву повертає null. */
    public Double average(int... values) {
        if (values == null || values.length == 0) {
            return null;
        }
        long sum = 0;
        for (int v : values) {
            sum += v;
        }
        return (double) sum / values.length;
    }
}
