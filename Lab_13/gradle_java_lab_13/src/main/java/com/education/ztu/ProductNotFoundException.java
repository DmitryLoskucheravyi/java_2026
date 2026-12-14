package com.education.ztu;

/**
 * Виняток: товар із заданим id відсутній у сховищі.
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(int id) {
        super("Товар з id=" + id + " не знайдено");
    }
}
