package com.education.ztu;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Збереження списку товарів у CSV-файл і читання з нього.
 */
public class ProductFileStorage {

    public void write(Path file, List<Product> products) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("id;name;price;quantity");
        for (Product p : products) {
            lines.add(p.getId() + ";" + p.getName() + ";" + p.getPrice() + ";" + p.getQuantity());
        }
        Files.write(file, lines, StandardCharsets.UTF_8);
    }

    /** @throws IOException якщо файлу немає або рядок має неправильний формат */
    public List<Product> read(Path file) throws IOException {
        List<Product> products = new ArrayList<>();
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        for (String line : lines.subList(1, lines.size())) {
            String[] f = line.split(";");
            if (f.length != 4) {
                throw new IOException("Некоректний рядок CSV: " + line);
            }
            products.add(new Product(Integer.parseInt(f[0]), f[1], f[2], Integer.parseInt(f[3])));
        }
        return products;
    }
}
