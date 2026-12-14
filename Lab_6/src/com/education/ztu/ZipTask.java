package com.education.ztu;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/**
 * Завдання 7: архівування вмісту directory_for_files (ZipOutputStream) і перегляд архіву (ZipInputStream).
 */
public class ZipTask {

    private static final String ARCHIVE_NAME = "archive.zip";

    public static void main(String[] args) throws IOException {
        File archive = Files.file(ARCHIVE_NAME);
        try (ZipOutputStream zip = new ZipOutputStream(new FileOutputStream(archive))) {
            addToZip(zip, Files.BASE_DIR, "");
        }
        System.out.println("Архів створено: " + archive.getPath() + " (" + archive.length() + " байт)");

        System.out.println("\nВміст архіву:");
        System.out.printf("%-45s %10s%n", "Запис", "Розмір, Б");
        try (ZipInputStream zip = new ZipInputStream(new FileInputStream(archive))) {
            ZipEntry entry;
            byte[] buffer = new byte[4096];
            while ((entry = zip.getNextEntry()) != null) {
                long size = 0;
                int count;
                while ((count = zip.read(buffer)) != -1) {
                    size += count;
                }
                System.out.printf("%-45s %10s%n", entry.getName(), entry.isDirectory() ? "папка" : size);
                zip.closeEntry();
            }
        }
    }

    private static void addToZip(ZipOutputStream zip, File dir, String prefix) throws IOException {
        File[] items = dir.listFiles();
        if (items == null) {
            return;
        }
        for (File item : items) {
            if (item.getName().equals(ARCHIVE_NAME)) {
                continue;   // сам архів не додаємо в себе
            }
            String name = prefix + item.getName();
            if (item.isDirectory()) {
                zip.putNextEntry(new ZipEntry(name + "/"));
                zip.closeEntry();
                addToZip(zip, item, name + "/");
            } else {
                zip.putNextEntry(new ZipEntry(name));
                try (FileInputStream in = new FileInputStream(item)) {
                    in.transferTo(zip);
                }
                zip.closeEntry();
            }
        }
    }
}
