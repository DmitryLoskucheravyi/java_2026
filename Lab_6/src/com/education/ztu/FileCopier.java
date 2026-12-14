package com.education.ztu;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Завдання 4: копіювання текстового файлу (символьні потоки) і картинки (байтові потоки).
 */
public class FileCopier {

    public static void copyText(File source, File target) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(source, StandardCharsets.UTF_8));
             BufferedWriter writer = new BufferedWriter(new FileWriter(target, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static void copyBinary(File source, File target) throws IOException {
        try (FileInputStream in = new FileInputStream(source);
             FileOutputStream out = new FileOutputStream(target)) {
            byte[] buffer = new byte[4096];
            int count;
            while ((count = in.read(buffer)) != -1) {
                out.write(buffer, 0, count);
            }
        }
    }

    /** Створює картинку для копіювання, щоб програма не залежала від зовнішніх файлів. */
    static void createImage(File file) throws IOException {
        BufferedImage image = new BufferedImage(400, 200, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setPaint(new GradientPaint(0, 0, new Color(0x1E88E5), 400, 200, new Color(0xFDD835)));
        g.fillRect(0, 0, 400, 200);
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 36));
        g.drawString("Java Lab 6", 105, 112);
        g.dispose();
        ImageIO.write(image, "png", file);
    }

    public static void main(String[] args) throws IOException {
        File receipt = Files.file("receipt.txt");
        if (!receipt.exists()) {
            ReceiptFileTask.main(args);
        }
        File receiptCopy = Files.file("receipt_copy.txt");
        copyText(receipt, receiptCopy);
        System.out.printf("Текст: %s (%d байт) -> %s (%d байт)%n",
                receipt.getName(), receipt.length(), receiptCopy.getName(), receiptCopy.length());

        File image = Files.file("image.png");
        createImage(image);
        File imageCopy = Files.file("image_copy.png");
        copyBinary(image, imageCopy);
        System.out.printf("Картинка: %s (%d байт) -> %s (%d байт)%n",
                image.getName(), image.length(), imageCopy.getName(), imageCopy.length());
        System.out.println("Розміри збігаються: " + (image.length() == imageCopy.length()
                && receipt.length() == receiptCopy.length()));
    }
}
