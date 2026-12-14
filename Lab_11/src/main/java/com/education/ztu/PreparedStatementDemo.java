package com.education.ztu;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 * Завдання 4: робота з базою через PreparedStatement.
 */
public class PreparedStatementDemo {

    static final String INSERT = "INSERT INTO products (name, category, brand, price, quantity) VALUES (?, ?, ?, ?, ?)";

    public static void main(String[] args) throws SQLException {
        List<Product> newProducts = List.of(
                new Product("Смартфон iPhone 15", "Смартфони", "Apple", "38999.00", 4),
                new Product("Навушники AirPods Pro 2", "Аудіо", "Apple", "9999.00", 11),
                new Product("Монітор 27GR75Q", "Монітори", "LG", "11999.00", 8),
                new Product("Павербанк 20000 mAh", "Аксесуари", "Xiaomi", "1299.00", 50),
                new Product("Смарт-годинник Watch6", "Гаджети", "Samsung", "10499.00", 10));

        try (Connection connection = DBConnection.getConnection()) {
            try (PreparedStatement insert = connection.prepareStatement(INSERT)) {
                for (Product p : newProducts) {
                    insert.setString(1, p.getName());
                    insert.setString(2, p.getCategory());
                    insert.setString(3, p.getBrand());
                    insert.setBigDecimal(4, p.getPrice());
                    insert.setInt(5, p.getQuantity());
                    insert.addBatch();
                }
                System.out.println("Додано ще " + insert.executeBatch().length + " товарів\n");
            }

            try (PreparedStatement byCategory = connection.prepareStatement(
                    "SELECT * FROM products WHERE category = ? ORDER BY price")) {
                byCategory.setString(1, "Смартфони");
                try (ResultSet rs = byCategory.executeQuery()) {
                    ProductTable.print("Категорія «Смартфони»", ProductTable.read(rs));
                }
            }

            try (PreparedStatement byBrand = connection.prepareStatement(
                    "SELECT * FROM products WHERE brand = ? AND price > ? ORDER BY price")) {
                byBrand.setString(1, "Samsung");
                byBrand.setBigDecimal(2, new BigDecimal("10000"));
                try (ResultSet rs = byBrand.executeQuery()) {
                    System.out.println();
                    ProductTable.print("Бренд Samsung, ціна > 10000", ProductTable.read(rs));
                }
            }

            try (PreparedStatement delete = connection.prepareStatement("DELETE FROM products")) {
                System.out.println("\nDELETE FROM products: видалено " + delete.executeUpdate() + " записів");
            }
            try (PreparedStatement count = connection.prepareStatement("SELECT COUNT(*) FROM products");
                 ResultSet rs = count.executeQuery()) {
                rs.next();
                System.out.println("Записів у таблиці: " + rs.getInt(1));
            }
        }
    }
}
