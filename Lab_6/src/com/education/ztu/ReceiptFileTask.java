package com.education.ztu;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

/**
 * Завдання 3: запис чеку у текстовий файл і читання з нього (без try-with-resources).
 */
public class ReceiptFileTask {

    public static void main(String[] args) {
        File file = Files.file("receipt.txt");
        Receipt receipt = Receipt.sample(LocalDateTime.now());

        write(receipt.format(), file);
        System.out.println("Чек записано у файл: " + file.getPath() + " (" + file.length() + " байт)");
        System.out.println("Вміст файлу:");
        System.out.print(read(file));
    }

    static void write(String text, File file) {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(file, StandardCharsets.UTF_8));
            writer.print(text);
        } catch (IOException e) {
            System.out.println("Помилка запису: " + e.getMessage());
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }

    static String read(File file) {
        StringBuilder text = new StringBuilder();
        FileReader reader = null;
        try {
            reader = new FileReader(file, StandardCharsets.UTF_8);
            char[] buffer = new char[256];
            int count;
            while ((count = reader.read(buffer)) != -1) {
                text.append(buffer, 0, count);
            }
        } catch (IOException e) {
            System.out.println("Помилка читання: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("Помилка закриття файлу: " + e.getMessage());
                }
            }
        }
        return text.toString();
    }
}
