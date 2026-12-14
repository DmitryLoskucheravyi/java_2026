package com.education.ztu;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Товар: назва, ціна, кількість на складі.
 * Клас final: конструктор кидає винятки, і SpotBugs (CT_CONSTRUCTOR_THROW) забороняє
 * успадкування від такого класу.
 */
public final class Product {

    private int id;
    private final String name;
    private BigDecimal price;
    private int quantity;

    public Product(int id, String name, String price, int quantity) {
        this(id, name, new BigDecimal(price), quantity);
    }

    public Product(int id, String name, BigDecimal price, int quantity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва товару не може бути порожньою");
        }
        if (price.signum() < 0) {
            throw new IllegalArgumentException("Ціна не може бути від'ємною: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Кількість не може бути від'ємною: " + quantity);
        }
        this.id = id;
        this.name = name;
        this.price = price.setScale(2, RoundingMode.HALF_UP);
        this.quantity = quantity;
    }

    /** Копія товару — новий об'єкт з тими самими значеннями. */
    public Product copy() {
        return new Product(id, name, price, quantity);
    }

    /** Вартість усіх одиниць товару на складі. */
    public BigDecimal totalCost() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    public boolean isInStock() {
        return quantity > 0;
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price.setScale(2, RoundingMode.HALF_UP);
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Product)) {
            return false;
        }
        Product p = (Product) o;
        return id == p.id && quantity == p.quantity && name.equals(p.name) && price.equals(p.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, quantity);
    }

    @Override
    public String toString() {
        return String.format("Product{id=%d, name='%s', price=%s, quantity=%d}", id, name, price, quantity);
    }
}
