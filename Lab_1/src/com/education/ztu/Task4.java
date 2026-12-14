package com.education.ztu;

import java.util.Scanner;

/**
 * Програма 4: найбільший спільний дільник двох цілих додатних чисел
 * (алгоритм Евкліда).
 */
public class Task4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = readPositive(scanner, "Введіть перше додатне число: ");
        int b = readPositive(scanner, "Введіть друге додатне число: ");

        System.out.println("НСД(" + a + ", " + b + ") = " + gcd(a, b));
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    private static int readPositive(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            int value = scanner.nextInt();
            if (value > 0) {
                return value;
            }
            System.out.println("Число має бути додатним, спробуйте ще раз.");
        }
    }
}
