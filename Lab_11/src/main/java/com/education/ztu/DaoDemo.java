package com.education.ztu;

import com.education.ztu.dao.ProductDAO;

import java.math.BigDecimal;
import java.sql.SQLException;

/**
 * Завдання 6: тестовий клас — CRUD через ProductDAO.
 */
public class DaoDemo {

    public static void main(String[] args) throws SQLException {
        ProductDAO dao = new ProductDAO();

        System.out.println("--- create ---");
        Product phone = dao.create(new Product("Смартфон Pixel 8", "Смартфони", "Google", "24999.00", 6));
        Product router = dao.create(new Product("Роутер Archer AX55", "Мережа", "TP-Link", "3299.00", 14));
        dao.create(new Product("Мишка G305", "Аксесуари", "Logitech", "1399.00", 30));
        System.out.println("Додано товари з id " + phone.getId() + ", " + router.getId() + " і ще один");
        ProductTable.print("findAll", dao.findAll());

        System.out.println("\n--- findById(" + phone.getId() + ") ---");
        dao.findById(phone.getId()).ifPresent(System.out::println);
        System.out.println("findById(9999): " + dao.findById(9999).map(Product::toString).orElse("не знайдено"));

        System.out.println("\n--- update: ціна смартфона 24999 -> 22499, кількість 6 -> 4 ---");
        phone.setPrice(new BigDecimal("22499.00"));
        phone.setQuantity(4);
        System.out.println("update: " + dao.update(phone));
        dao.findById(phone.getId()).ifPresent(System.out::println);

        System.out.println("\n--- findByBrand(Logitech) ---");
        dao.findByBrand("Logitech").forEach(System.out::println);

        System.out.println("\n--- delete(" + router.getId() + ") ---");
        System.out.println("delete: " + dao.delete(router.getId()));
        System.out.println("delete повторно: " + dao.delete(router.getId()));
        ProductTable.print("findAll після видалення", dao.findAll());
    }
}
