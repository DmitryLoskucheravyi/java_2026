package com.education.ztu;

import java.math.BigDecimal;

/**
 * Товар у чеку. Ціна зберігається в гривнях.
 */
public class Product {

    private final String code;
    private final String name;
    private final String categoryCode;
    private final String category;
    private final BigDecimal price;

    public Product(String code, String name, String categoryCode, String category, String price) {
        this.code = code;
        this.name = name;
        this.categoryCode = categoryCode;
        this.category = category;
        this.price = new BigDecimal(price);
    }

    /** Ключ для пошуку назви товару в ResourceBundle. */
    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
