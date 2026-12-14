package com.education.ztu;

/**
 * Тестові товари для всіх демонстрацій.
 */
public final class Products {

    public static final Product MILK = new Product("Молоко", "Молочні", 42.5, 30);
    public static final Product BREAD = new Product("Хліб", "Випічка", 28.0, 50);
    public static final Product CHEESE = new Product("Сир", "Молочні", 189.9, 12);
    public static final Product APPLE = new Product("Яблука", "Фрукти", 35.0, 80);
    public static final Product COFFEE = new Product("Кава", "Напої", 245.0, 15);
    public static final Product TEA = new Product("Чай", "Напої", 89.0, 25);
    public static final Product BANANA = new Product("Банани", "Фрукти", 62.0, 40);

    private Products() {
    }
}
