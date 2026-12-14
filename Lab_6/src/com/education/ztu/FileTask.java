package com.education.ztu;

import java.io.File;
import java.io.IOException;

/**
 * Завдання 6: робота з класом File.
 */
public class FileTask {

    public static void main(String[] args) throws IOException {
        File renamed = Files.file("renamed_inner_directory");
        if (renamed.exists()) {
            deleteRecursively(renamed);   // щоб програму можна було запускати повторно
            System.out.println("Видалено результат попереднього запуску: " + renamed.getName());
        }

        File inner = Files.file("inner_directory");
        System.out.println("mkdir inner_directory: " + inner.mkdir());
        System.out.println("Абсолютний шлях: " + inner.getAbsolutePath());
        System.out.println("Батьківська директорія: " + inner.getAbsoluteFile().getParentFile().getName());

        File first = new File(inner, "first.txt");
        File second = new File(inner, "second.txt");
        System.out.println("createNewFile first.txt: " + first.createNewFile());
        System.out.println("createNewFile second.txt: " + second.createNewFile());
        ReceiptFileTask.write("Файл, що залишиться після видалення second.txt\n", first);
        System.out.println("delete second.txt: " + second.delete());

        System.out.println("renameTo renamed_inner_directory: " + inner.renameTo(renamed));

        System.out.println("\nВміст " + Files.BASE_DIR.getName() + ":");
        System.out.printf("%-28s %-7s %10s%n", "Назва", "Тип", "Розмір, Б");
        print(Files.BASE_DIR, "");
    }

    private static void print(File dir, String indent) {
        File[] items = dir.listFiles();
        if (items == null) {
            return;
        }
        for (File item : items) {
            long size = item.isDirectory() ? folderSize(item) : item.length();
            System.out.printf("%-28s %-7s %10d%n", indent + item.getName(),
                    item.isDirectory() ? "папка" : "файл", size);
            if (item.isDirectory()) {
                print(item, indent + "  ");
            }
        }
    }

    private static long folderSize(File dir) {
        long size = 0;
        File[] items = dir.listFiles();
        if (items != null) {
            for (File item : items) {
                size += item.isDirectory() ? folderSize(item) : item.length();
            }
        }
        return size;
    }

    private static void deleteRecursively(File file) {
        File[] items = file.listFiles();
        if (items != null) {
            for (File item : items) {
                deleteRecursively(item);
            }
        }
        if (!file.delete()) {
            System.out.println("Не вдалося видалити " + file);
        }
    }
}
