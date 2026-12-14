package com.education.ztu;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;

/**
 * Бізнес-логіка роботи з товарами. Залежність ProductRepository передається через конструктор.
 */
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product getProduct(int id) {
        Product product = repository.findById(id);
        if (product == null) {
            throw new ProductNotFoundException(id);
        }
        return product;
    }

    public Product addProduct(Product product) {
        if (product.getPrice().signum() == 0) {
            throw new IllegalArgumentException("Товар з нульовою ціною не додається");
        }
        return repository.save(product);
    }

    /** Знижка у відсотках (0..100), нова ціна зберігається в сховищі. */
    public Product applyDiscount(int id, int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Знижка має бути в межах 0..100%");
        }
        Product product = getProduct(id);
        BigDecimal factor = BigDecimal.valueOf(100 - percent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        product.setPrice(product.getPrice().multiply(factor));
        return repository.save(product);
    }

    /** Загальна вартість усіх товарів на складі. */
    public BigDecimal totalValue() {
        return repository.findAll().stream()
                .map(Product::totalCost)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /** Найдешевший товар або null, якщо сховище порожнє. */
    public Product findCheapest() {
        return repository.findAll().stream()
                .min(Comparator.comparing(Product::getPrice))
                .orElse(null);
    }

    /** Видаляє всі товари, яких немає в наявності, і повертає їх кількість. */
    public int removeOutOfStock() {
        int removed = 0;
        for (Product p : repository.findAll()) {
            if (!p.isInStock() && repository.delete(p.getId())) {
                removed++;
            }
        }
        return removed;
    }
}
