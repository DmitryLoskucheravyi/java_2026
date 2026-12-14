package com.education.ztu;

import java.time.LocalDateTime;

/**
 * Запуск усіх завдань лабораторної роботи по черзі.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Завдання 2: String ===");
        StringTasks.main(args);
        System.out.println("\n=== Завдання 3: StringBuilder ===");
        StringBuilderTasks.main(args);
        System.out.println("\n=== Завдання 4: чек (Formatter) ===");
        System.out.print(Receipt.sample(LocalDateTime.now()).format());
        System.out.println("\n=== Завдання 5: інтернаціоналізація ===");
        I18nReceipt.main(args);
        System.out.println("=== Завдання 6: дати ===");
        DateTasks.main(args);
    }
}
