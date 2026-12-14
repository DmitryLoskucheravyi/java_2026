package com.education.ztu;

import java.util.Scanner;

/**
 * Програма 2: додавання двох цілих чисел, введених з клавіатури.
 */
public class Task2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть перше ціле число: ");
        int first = scanner.nextInt();
        System.out.print("Введіть друге ціле число: ");
        int second = scanner.nextInt();

        // long, щоб сума двох великих int не переповнилась
        long sum = (long) first + second;
        System.out.println(first + " + " + second + " = " + sum);
    }
}
