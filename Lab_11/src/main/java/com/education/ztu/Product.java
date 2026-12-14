package com.education.ztu;

import java.math.BigDecimal;

/**
 * Товар — рядок таблиці products.
 */
public class Product {

    private int id;
    private String name;
    private String category;
    private String brand;
    private BigDecimal price;
    private int quantity;

    public Product(String name, String category, String brand, String price, int quantity) {
        this(0, name, category, brand, new BigDecimal(price), quantity);
    }

    public Product(int id, String name, String category, String brand, BigDecimal price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getBrand() {
        return brand;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("%-3d %-22s %-12s %-10s %10.2f %5d", id, name, category, brand, price, quantity);
    }
}
