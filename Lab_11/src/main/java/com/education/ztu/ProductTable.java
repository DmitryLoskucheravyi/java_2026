package com.education.ztu;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Допоміжні методи: перетворення ResultSet на товари та вивід таблиці.
 */
public final class ProductTable {

    private ProductTable() {
    }

    public static List<Product> read(ResultSet rs) throws SQLException {
        List<Product> products = new ArrayList<>();
        while (rs.next()) {
            products.add(new Product(rs.getInt("id"), rs.getString("name"), rs.getString("category"),
                    rs.getString("brand"), rs.getBigDecimal("price"), rs.getInt("quantity")));
        }
        return products;
    }

    public static void print(String title, List<Product> products) {
        System.out.println(title + " (" + products.size() + "):");
        System.out.println(String.format("%-3s %-22s %-12s %-10s %10s %5s", "id", "Назва", "Категорія", "Бренд",
                "Ціна", "К-сть"));
        products.forEach(System.out::println);
    }
}
