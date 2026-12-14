package com.education.ztu;

import java.util.Objects;

/**
 * Товар на складі. Природний порядок — за назвою.
 */
public class Product implements Comparable<Product> {

    private String name;
    private String category;
    private double price;
    private int quantity;

    public Product(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    /** Загальна вартість товару на складі. */
    public double getTotalCost() {
        return price * quantity;
    }

    /** Знижка на товар у відсотках. */
    public void applyDiscount(double percent) {
        price = Math.round(price * (100 - percent)) / 100.0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public int compareTo(Product other) {
        return name.compareTo(other.name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Product)) {
            return false;
        }
        Product product = (Product) o;
        return Double.compare(product.price, price) == 0 && quantity == product.quantity
                && Objects.equals(name, product.name) && Objects.equals(category, product.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, category, price, quantity);
    }

    @Override
    public String toString() {
        return name + "(" + price + " грн x" + quantity + ")";
    }
}
