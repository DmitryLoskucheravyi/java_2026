package com.education.ztu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

/**
 * З'єднання з базою даних. Параметри читаються з db.properties через ResourceBundle.
 */
public final class DBConnection {

    private static final ResourceBundle CONFIG = ResourceBundle.getBundle("db");

    private DBConnection() {
    }

    /** З'єднання з базою store. */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(CONFIG.getString("url"), CONFIG.getString("user"),
                CONFIG.getString("password"));
    }

    /** З'єднання з сервером без вибраної бази — потрібне, щоб створити саму базу. */
    public static Connection getServerConnection() throws SQLException {
        return DriverManager.getConnection(CONFIG.getString("server.url"), CONFIG.getString("user"),
                CONFIG.getString("password"));
    }
}
