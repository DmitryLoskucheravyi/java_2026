package com.education.ztu;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(int id) {
        super("Товар з id=" + id + " не знайдено");
    }
}
