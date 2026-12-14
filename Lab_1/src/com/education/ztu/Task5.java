package com.education.ztu;

import java.util.Scanner;

/**
 * Програма 5: сума цифр цілого додатного числа.
 */
public class Task5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long number;
        do {
            System.out.print("Введіть ціле додатне число: ");
            number = scanner.nextLong();
            if (number <= 0) {
                System.out.println("Число має бути додатним, спробуйте ще раз.");
            }
        } while (number <= 0);

        System.out.println("Сума цифр числа " + number + " = " + digitSum(number));
    }

    static int digitSum(long number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }
}
