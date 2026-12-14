package com.education.ztu;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.education.ztu.StreamTasks.PRODUCTS;

/**
 * Завдання 5: завдання 4, де можливо, переписане з посиланнями на методи та конструктори.
 */
public class StreamMethodRefs {

    public static void main(String[] args) {
        System.out.println("Бренди:");
        Arrays.stream(PRODUCTS)
                .map(Product::getBrand)                       // посилання на метод екземпляра
                .distinct()
                .forEach(System.out::println);                // посилання на метод конкретного об'єкта

        System.out.println("\n2 товари з ціною < 1000:");
        Arrays.stream(PRODUCTS)
                .filter(p -> p.getPrice() < 1000)             // умова з константою — лямбда лишається
                .limit(2)
                .forEach(System.out::println);

        int totalCount = Arrays.stream(PRODUCTS)
                .map(Product::getCount)
                .reduce(0, Integer::sum);                     // посилання на статичний метод
        System.out.println("\nЗагальна кількість одиниць: " + totalCount);

        Map<String, List<Product>> byBrand = Arrays.stream(PRODUCTS)
                .collect(Collectors.groupingBy(Product::getBrand));
        System.out.println("\nГрупування за брендом: " + byBrand.keySet());

        Product[] sorted = Arrays.stream(PRODUCTS)
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .toArray(Product[]::new);                     // посилання на конструктор масиву
        System.out.println("\nНайдешевший: " + sorted[0] + ", найдорожчий: " + sorted[sorted.length - 1]);

        List<String> upperNames = Arrays.stream(PRODUCTS)
                .map(Product::getName)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("\nНазви у верхньому регістрі: " + upperNames);

        List<Integer> parsed = Arrays.stream("5 8 13".split(" "))
                .map(Integer::valueOf)
                .collect(Collectors.toList());
        System.out.println("Integer::valueOf для \"5 8 13\": " + parsed);
    }
}
