package com.education.ztu.dao;

import com.education.ztu.Product;
import com.education.ztu.ProductTable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

/**
 * DAO для таблиці products.
 */
public class ProductDAO extends AbstractDAO<Product, Integer> {

    @Override
    public Product create(Product p) throws SQLException {
        String sql = "INSERT INTO products (name, category, brand, price, quantity) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setString(3, p.getBrand());
            ps.setBigDecimal(4, p.getPrice());
            ps.setInt(5, p.getQuantity());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    p.setId(keys.getInt(1));
                }
            }
            return p;
        }
    }

    @Override
    public Optional<Product> findById(Integer id) throws SQLException {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM products WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return ProductTable.read(rs).stream().findFirst();
            }
        }
    }

    @Override
    public List<Product> findAll() throws SQLException {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM products ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            return ProductTable.read(rs);
        }
    }

    /** Додатковий запит: товари бренду. */
    public List<Product> findByBrand(String brand) throws SQLException {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM products WHERE brand = ? ORDER BY price")) {
            ps.setString(1, brand);
            try (ResultSet rs = ps.executeQuery()) {
                return ProductTable.read(rs);
            }
        }
    }

    @Override
    public boolean update(Product p) throws SQLException {
        String sql = "UPDATE products SET name = ?, category = ?, brand = ?, price = ?, quantity = ? WHERE id = ?";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setString(3, p.getBrand());
            ps.setBigDecimal(4, p.getPrice());
            ps.setInt(5, p.getQuantity());
            ps.setInt(6, p.getId());
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM products WHERE id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}
