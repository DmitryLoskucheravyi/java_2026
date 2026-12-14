package com.education.ztu;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Програма 6: масив з n чисел Фібоначчі у зростаючому порядку
 * та новий масив зі зворотною послідовністю.
 */
public class Task6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість елементів n: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("n має бути більшим за 0");
            return;
        }
        if (n > 92) {
            // 93-тє число Фібоначчі вже не вміщується в long
            System.out.println("n обмежено значенням 92 (максимум для типу long)");
            n = 92;
        }

        long[] fibonacci = new long[n];
        for (int i = 0; i < n; i++) {
            fibonacci[i] = i < 2 ? 1 : fibonacci[i - 1] + fibonacci[i - 2];
        }

        long[] reversed = new long[n];
        for (int i = 0; i < n; i++) {
            reversed[i] = fibonacci[n - 1 - i];
        }

        System.out.println("Зростаюча послідовність: " + Arrays.toString(fibonacci));
        System.out.println("Зворотна послідовність:  " + Arrays.toString(reversed));
    }
}
