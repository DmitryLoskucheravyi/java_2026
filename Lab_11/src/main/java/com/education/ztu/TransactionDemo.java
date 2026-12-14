package com.education.ztu;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;

/**
 * Завдання 5: транзакція з точкою збереження. Другий запит містить синтаксичну помилку,
 * тому відкочується лише він, а перший товар зберігається.
 */
public class TransactionDemo {

    public static void main(String[] args) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement()) {
            connection.setAutoCommit(false);
            System.out.println("autoCommit = false — початок транзакції");
            Savepoint savepoint = null;
            try {
                statement.executeUpdate("INSERT INTO products (name, category, brand, price, quantity) "
                        + "VALUES ('Фітнес-браслет Band 8', 'Гаджети', 'Xiaomi', 1499.00, 35)");
                System.out.println("1-й запит виконано: додано фітнес-браслет");

                savepoint = connection.setSavepoint("after_first_product");
                System.out.println("Створено точку збереження " + savepoint.getSavepointName());

                statement.executeUpdate("INSRT INTO products (name, category, brand, price, quantity) "
                        + "VALUES ('Електросамокат', 'Транспорт', 'Segway', 18999.00, 3)");
                System.out.println("2-й запит виконано");
            } catch (SQLException e) {
                System.out.println("Помилка в 2-му запиті: " + e.getMessage().lines().findFirst().orElse(""));
                if (savepoint != null) {
                    connection.rollback(savepoint);
                    System.out.println("rollback до точки збереження " + savepoint.getSavepointName());
                } else {
                    connection.rollback();
                }
            }
            connection.commit();
            System.out.println("commit\n");
            connection.setAutoCommit(true);

            try (ResultSet rs = statement.executeQuery("SELECT * FROM products ORDER BY id")) {
                ProductTable.print("Товари після транзакції", ProductTable.read(rs));
            }
        }
    }
}
