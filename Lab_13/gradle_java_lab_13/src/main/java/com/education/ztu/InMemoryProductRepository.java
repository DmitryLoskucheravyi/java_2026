package com.education.ztu;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Реалізація сховища в пам'яті (у тестах використовується як шпигун @Spy).
 */
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Integer, Product> storage = new LinkedHashMap<>();
    private int nextId = 1;

    @Override
    public Product findById(int id) {
        return storage.get(id);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == 0) {
            product.setId(nextId++);
        }
        storage.put(product.getId(), product);
        return product;
    }

    @Override
    public boolean delete(int id) {
        return storage.remove(id) != null;
    }
}
