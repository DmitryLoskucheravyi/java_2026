package com.education.ztu;

import java.io.IOException;

/**
 * Запуск усіх завдань по черзі.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        System.out.println("=== Завдання 2: перевірка логіну та паролю ===");
        CredentialsChecker.main(args);
        System.out.println("\n=== Завдання 3: чек у файлі ===");
        ReceiptFileTask.main(args);
        System.out.println("\n=== Завдання 4: копіювання файлів ===");
        FileCopier.main(args);
        System.out.println("\n=== Завдання 5: RandomAccessFile ===");
        RandomAccessTask.main(args);
        System.out.println("\n=== Завдання 6: клас File ===");
        FileTask.main(args);
        System.out.println("\n=== Завдання 7: ZIP-архів ===");
        ZipTask.main(args);
    }
}
