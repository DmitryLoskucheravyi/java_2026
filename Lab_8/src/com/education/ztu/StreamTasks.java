package com.education.ztu;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Завдання 4: Stream API (варіант з лямбда-виразами).
 */
public class StreamTasks {

    static final Product[] PRODUCTS = {
            new Product("Смартфон", "Samsung", 15999, 12),
            new Product("Навушники", "Sony", 899, 40),
            new Product("Телевізор", "LG", 21500, 5),
            new Product("Зарядний пристрій", "Samsung", 650, 75),
            new Product("Ноутбук", "Lenovo", 32999, 8),
            new Product("Мишка", "Logitech", 549, 60),
            new Product("Клавіатура", "Logitech", 1299, 25),
            new Product("Планшет", "Lenovo", 9999, 10),
            new Product("Чохол", "Samsung", 399, 100),
            new Product("Колонка", "Sony", 2499, 18),
    };

    public static void main(String[] args) {
        System.out.println("Бренди (map, distinct):");
        Arrays.stream(PRODUCTS)
                .map(p -> p.getBrand())
                .distinct()
                .forEach(brand -> System.out.println("  " + brand));

        System.out.println("\n2 товари з ціною < 1000 (filter, limit):");
        Arrays.stream(PRODUCTS)
                .filter(p -> p.getPrice() < 1000)
                .limit(2)
                .forEach(p -> System.out.println("  " + p));

        int totalCount = Arrays.stream(PRODUCTS)
                .map(p -> p.getCount())
                .reduce(0, (a, b) -> a + b);
        System.out.println("\nЗагальна кількість одиниць товарів на складі (reduce): " + totalCount);

        System.out.println("\nГрупування за брендом (Collectors.groupingBy):");
        Map<String, List<Product>> byBrand = Arrays.stream(PRODUCTS)
                .collect(Collectors.groupingBy(p -> p.getBrand()));
        byBrand.forEach((brand, list) -> System.out.println("  " + brand + ": " + list));

        System.out.println("\nСортування за зростанням ціни -> масив (sorted, toArray):");
        Product[] sorted = Arrays.stream(PRODUCTS)
                .sorted((a, b) -> Double.compare(a.getPrice(), b.getPrice()))
                .toArray(size -> new Product[size]);
        for (Product p : sorted) {
            System.out.println("  " + p);
        }

        System.out.println("\nДодатково:");
        System.out.println("  Є товар дорожчий за 30000 (anyMatch): "
                + Arrays.stream(PRODUCTS).anyMatch(p -> p.getPrice() > 30000));
        System.out.println("  Усі товари є в наявності (allMatch): "
                + Arrays.stream(PRODUCTS).allMatch(p -> p.getCount() > 0));
        System.out.printf("  Середня ціна (mapToDouble, average): %.2f грн%n",
                Arrays.stream(PRODUCTS).mapToDouble(p -> p.getPrice()).average().orElse(0));
        System.out.printf("  Вартість складу (summingDouble): %.2f грн%n",
                Arrays.stream(PRODUCTS).collect(Collectors.summingDouble(p -> p.getPrice() * p.getCount())));
        System.out.println("  Дешеві / дорогі (partitioningBy, ціна < 1000): "
                + Arrays.stream(PRODUCTS).collect(Collectors.partitioningBy(p -> p.getPrice() < 1000,
                Collectors.counting())));
        System.out.println("  Назви через кому (joining): "
                + Arrays.stream(PRODUCTS).map(p -> p.getName()).collect(Collectors.joining(", ")));
    }
}
