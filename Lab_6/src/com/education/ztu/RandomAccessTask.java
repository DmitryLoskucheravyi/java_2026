package com.education.ztu;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;

/**
 * Завдання 5: дописування тексту в кількох місцях файлу за допомогою RandomAccessFile.
 * Запис у середину файлу перезаписує байти, тому для вставки «хвіст» файлу спершу зчитується,
 * а після нового тексту записується назад.
 */
public class RandomAccessTask {

    public static void main(String[] args) throws IOException {
        File file = Files.file("products.txt");
        ReceiptFileTask.write("""
                1. Джинси - 1500,78 грн
                2. Спідниця - 1000,56 грн
                3. Краватка - 500,78 грн
                """, file);
        System.out.println("Початковий файл:");
        System.out.print(ReceiptFileTask.read(file));

        try (RandomAccessFile raf = new RandomAccessFile(file, "rw")) {
            insert(raf, 0, "СПИСОК ТОВАРІВ\n");
            insert(raf, offsetAfterLine(raf, 3), "2a. Сорочка - 899,99 грн\n");
            insert(raf, raf.length(), "4. Кросівки - 3199,90 грн\n5. Шарф - 420,00 грн\n");
        }

        System.out.println("\nПісля дописування на початку, в середині та в кінці:");
        System.out.print(ReceiptFileTask.read(file));
    }

    /** Вставляє текст у позицію position (у байтах), не втрачаючи наступний вміст. */
    static void insert(RandomAccessFile raf, long position, String text) throws IOException {
        raf.seek(position);
        byte[] tail = new byte[(int) (raf.length() - position)];
        raf.readFully(tail);
        raf.seek(position);
        raf.write(text.getBytes(StandardCharsets.UTF_8));
        raf.write(tail);
    }

    /** Позиція одразу після lineCount-го рядка. Шукаємо байти '\n', бо кирилиця в UTF-8 займає 2 байти. */
    static long offsetAfterLine(RandomAccessFile raf, int lineCount) throws IOException {
        raf.seek(0);
        int lines = 0;
        int b;
        while (lines < lineCount && (b = raf.read()) != -1) {
            if (b == '\n') {
                lines++;
            }
        }
        return raf.getFilePointer();
    }
}
