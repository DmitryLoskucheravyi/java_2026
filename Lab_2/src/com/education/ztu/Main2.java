package com.education.ztu;

/**
 * Демонстрація статичних методів класу Operation (Завдання 3).
 */
public class Main2 {

    public static void main(String[] args) {
        int[] numbers = {12, 5, 8, -3, 20};

        System.out.println("=== Методи класу Operation ===");
        System.out.println("addition(12, 5, 8, -3, 20)       = " + Operation.addition(numbers));
        System.out.println("subtraction(100, 30, 20)         = " + Operation.subtraction(100, 30, 20));
        System.out.println("multiplication(2, 3, 4, 5)       = " + Operation.multiplication(2, 3, 4, 5));
        System.out.println("division(100, 4, 5)              = " + Operation.division(100, 4, 5));
        System.out.println("average(12, 5, 8, -3, 20)        = " + Operation.average(numbers));
        System.out.println("maximum(12, 5, 8, -3, 20)        = " + Operation.maximum(numbers));
        System.out.println("minimum(12, 5, 8, -3, 20)        = " + Operation.minimum(numbers));
        System.out.println("addition() без аргументів        = " + Operation.addition());

        try {
            Operation.division(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("division(10, 0)                  -> помилка: " + e.getMessage());
        }
        try {
            Operation.maximum();
        } catch (IllegalArgumentException e) {
            System.out.println("maximum() без аргументів         -> помилка: " + e.getMessage());
        }

        System.out.println("\n=== Значення enum Location ===");
        for (Location location : Location.values()) {
            System.out.println(location.ordinal() + ". " + location + " (" + location.getTitle() + ")");
        }
    }
}
