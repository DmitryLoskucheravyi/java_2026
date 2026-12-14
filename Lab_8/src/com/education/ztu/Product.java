package com.education.ztu;

/**
 * Товар на складі.
 */
public class Product {

    private final String name;
    private final String brand;
    private final double price;
    private final int count;

    public Product(String name, String brand, double price, int count) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public int getCount() {
        return count;
    }

    @Override
    public String toString() {
        return name + " (" + brand + ", " + price + " грн, " + count + " шт.)";
    }
}
