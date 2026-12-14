package com.education.ztu;

/**
 * Арифметичні операції над довільною кількістю аргументів (varargs).
 */
public final class Operation {

    private Operation() {
    }

    public static int addition(int... numbers) {
        int result = 0;
        for (int n : numbers) {
            result += n;
        }
        return result;
    }

    /** Від першого числа віднімаються всі наступні. */
    public static int subtraction(int... numbers) {
        checkNotEmpty(numbers);
        int result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            result -= numbers[i];
        }
        return result;
    }

    public static long multiplication(int... numbers) {
        checkNotEmpty(numbers);
        long result = 1;
        for (int n : numbers) {
            result *= n;
        }
        return result;
    }

    /** Перше число послідовно ділиться на всі наступні. */
    public static double division(int... numbers) {
        checkNotEmpty(numbers);
        double result = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                throw new ArithmeticException("Ділення на нуль");
            }
            result /= numbers[i];
        }
        return result;
    }

    public static float average(int... numbers) {
        checkNotEmpty(numbers);
        return (float) addition(numbers) / numbers.length;
    }

    public static int maximum(int... numbers) {
        checkNotEmpty(numbers);
        int max = numbers[0];
        for (int n : numbers) {
            max = Math.max(max, n);
        }
        return max;
    }

    public static int minimum(int... numbers) {
        checkNotEmpty(numbers);
        int min = numbers[0];
        for (int n : numbers) {
            min = Math.min(min, n);
        }
        return min;
    }

    private static void checkNotEmpty(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Потрібен хоча б один аргумент");
        }
    }
}
