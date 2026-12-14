package com.education.ztu;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;

/**
 * Завдання 4: чек з купленими товарами, сформований за допомогою класу Formatter.
 */
public class Receipt {

    private static final String LINE = "=".repeat(60);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    private final List<Product> products = new ArrayList<>();
    private final LocalDateTime purchaseTime;

    public Receipt(LocalDateTime purchaseTime) {
        this.purchaseTime = purchaseTime;
    }

    /** Кошик з 10 товарами для демонстрації. */
    public static Receipt sample(LocalDateTime purchaseTime) {
        Receipt receipt = new Receipt(purchaseTime);
        receipt.add(new Product("jeans", "Джинси", "women", "Жіночий одяг", "1500.78"));
        receipt.add(new Product("skirt", "Спідниця", "women", "Жіночий одяг", "1000.56"));
        receipt.add(new Product("tie", "Краватка", "men", "Чоловічий одяг", "500.78"));
        receipt.add(new Product("shirt", "Сорочка", "men", "Чоловічий одяг", "899.99"));
        receipt.add(new Product("dress", "Сукня", "women", "Жіночий одяг", "2350.00"));
        receipt.add(new Product("sneakers", "Кросівки", "shoes", "Взуття", "3199.90"));
        receipt.add(new Product("boots", "Черевики", "shoes", "Взуття", "2780.45"));
        receipt.add(new Product("cap", "Кепка", "accessories", "Аксесуари", "349.50"));
        receipt.add(new Product("scarf", "Шарф", "accessories", "Аксесуари", "420.00"));
        receipt.add(new Product("socks", "Шкарпетки", "men", "Чоловічий одяг", "89.90"));
        return receipt;
    }

    public void add(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() {
        return products;
    }

    public LocalDateTime getPurchaseTime() {
        return purchaseTime;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Product product : products) {
            total = total.add(product.getPrice());
        }
        return total;
    }

    /** Формує текст чеку українською (Formatter з українською локаллю — кома в дробовій частині). */
    public String format() {
        Formatter f = new Formatter(new StringBuilder(), new Locale("uk", "UA"));
        f.format("%-25s %s%n", "Дата та час покупки:", purchaseTime.format(DATE_FORMAT));
        f.format("%s%n", LINE);
        f.format("%-4s %-15s %-20s %15s%n", "№", "Товар", "Категорія", "Ціна");
        f.format("%s%n", LINE);
        int number = 1;
        for (Product p : products) {
            f.format("%-4s %-15s %-20s %13.2f ₴%n", number++ + ".", p.getName(), p.getCategory(), p.getPrice());
        }
        f.format("%s%n", LINE);
        f.format("%-41s %13.2f ₴%n", "Разом:", getTotal());
        String result = f.toString();
        f.close();
        return result;
    }

    public static void main(String[] args) {
        System.out.print(sample(LocalDateTime.now()).format());
    }
}
