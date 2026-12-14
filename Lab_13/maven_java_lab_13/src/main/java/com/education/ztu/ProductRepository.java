package com.education.ztu;

import java.util.List;

/**
 * Сховище товарів. У тестах сервісу підміняється моком Mockito.
 */
public interface ProductRepository {

    /** @return товар або null, якщо його немає */
    Product findById(int id);

    List<Product> findAll();

    Product save(Product product);

    boolean delete(int id);
}
