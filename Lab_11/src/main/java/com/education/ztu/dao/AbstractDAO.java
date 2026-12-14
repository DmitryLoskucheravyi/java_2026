package com.education.ztu.dao;

import com.education.ztu.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Базовий DAO з CRUD-операціями.
 *
 * @param <T> тип сутності
 * @param <K> тип первинного ключа
 */
public abstract class AbstractDAO<T, K> {

    protected Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }

    /** Додає сутність і повертає її з присвоєним ключем. */
    public abstract T create(T entity) throws SQLException;

    public abstract Optional<T> findById(K id) throws SQLException;

    public abstract List<T> findAll() throws SQLException;

    /** @return true, якщо запис оновлено */
    public abstract boolean update(T entity) throws SQLException;

    /** @return true, якщо запис видалено */
    public abstract boolean delete(K id) throws SQLException;
}
