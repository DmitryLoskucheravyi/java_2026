package com.education.ztu;

/**
 * Запуск усіх демонстрацій по черзі.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Завдання 3: ArrayList ===");
        ListDemo.main(args);
        System.out.println("\n=== Завдання 4: ArrayDeque ===");
        DequeDemo.main(args);
        System.out.println("\n=== Завдання 5: TreeSet ===");
        SetDemo.main(args);
        System.out.println("\n=== Завдання 5: HashMap ===");
        MapDemo.main(args);
        System.out.println("\n=== Завдання 6: Collections ===");
        CollectionsDemo.main(args);
    }
}
