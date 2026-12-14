package com.education.ztu;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Завдання 2–3: створення бази store і таблиці, заповнення batch-командами та вибірка через Statement.
 */
public class StatementDemo {

    static final String CREATE_TABLE = """
            CREATE TABLE products (
                id       INT AUTO_INCREMENT PRIMARY KEY,
                name     VARCHAR(100)  NOT NULL,
                category VARCHAR(50)   NOT NULL,
                brand    VARCHAR(50)   NOT NULL,
                price    DECIMAL(10,2) NOT NULL,
                quantity INT           NOT NULL DEFAULT 0
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4""";

    public static void main(String[] args) throws SQLException {
        try (Connection server = DBConnection.getServerConnection();
             Statement statement = server.createStatement()) {
            statement.executeUpdate("CREATE DATABASE IF NOT EXISTS store CHARACTER SET utf8mb4");
            System.out.println("База даних store готова");
        }

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement()) {
            System.out.println("З'єднання: " + connection.getMetaData().getURL());

            // DDL
            statement.execute("DROP TABLE IF EXISTS products");
            statement.execute(CREATE_TABLE);
            System.out.println("Таблицю products створено");

            // DML: 10 товарів одним пакетом
            String[] values = {
                    "('Смартфон Galaxy A55', 'Смартфони', 'Samsung', 15999.00, 12)",
                    "('Смартфон Redmi Note 13', 'Смартфони', 'Xiaomi', 8999.00, 20)",
                    "('Ноутбук IdeaPad 5', 'Ноутбуки', 'Lenovo', 32999.00, 7)",
                    "('Ноутбук VivoBook 15', 'Ноутбуки', 'Asus', 24999.00, 9)",
                    "('Навушники WH-1000XM5', 'Аудіо', 'Sony', 13499.00, 15)",
                    "('Колонка Flip 6', 'Аудіо', 'JBL', 4299.00, 30)",
                    "('Телевізор 55UR78', 'Телевізори', 'LG', 21500.00, 5)",
                    "('Планшет Galaxy Tab S9', 'Планшети', 'Samsung', 27999.00, 6)",
                    "('Мишка MX Master 3S', 'Аксесуари', 'Logitech', 4199.00, 25)",
                    "('Клавіатура K380', 'Аксесуари', 'Logitech', 1599.00, 40)",
            };
            for (String v : values) {
                statement.addBatch("INSERT INTO products (name, category, brand, price, quantity) VALUES " + v);
            }
            int[] counts = statement.executeBatch();
            System.out.println("executeBatch: додано " + counts.length + " записів\n");

            try (ResultSet rs = statement.executeQuery("SELECT * FROM products ORDER BY id")) {
                ProductTable.print("Усі товари", ProductTable.read(rs));
            }
        }
    }
}
