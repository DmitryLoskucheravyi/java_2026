package com.education.ztu;

import java.util.HashMap;
import java.util.Map;

import static com.education.ztu.Products.*;

/**
 * Завдання 5 (Map): HashMap «назва товару -> товар».
 */
public class MapDemo {

    public static void main(String[] args) {
        Map<String, Product> map = new HashMap<>();

        map.put(MILK.getName(), MILK);
        map.put(BREAD.getName(), BREAD);
        map.put(CHEESE.getName(), CHEESE);
        System.out.println("put: " + map);
        System.out.println("put з існуючим ключем повертає старе значення: "
                + map.put(BREAD.getName(), new Product("Хліб", "Випічка", 30.0, 45)));

        System.out.println("get(Сир): " + map.get("Сир"));
        System.out.println("get(Ананас): " + map.get("Ананас"));
        System.out.println("containsKey(Молоко): " + map.containsKey("Молоко"));
        System.out.println("containsValue(Сир): " + map.containsValue(CHEESE));

        map.putIfAbsent("Кава", COFFEE);
        map.putIfAbsent("Молоко", TEA);   // ключ уже є — значення не зміниться
        System.out.println("putIfAbsent(Кава), putIfAbsent(Молоко): " + map);

        System.out.println("keySet: " + map.keySet());
        System.out.println("values: " + map.values());

        Map<String, Product> other = new HashMap<>();
        other.put(TEA.getName(), TEA);
        other.put(APPLE.getName(), APPLE);
        map.putAll(other);
        System.out.println("putAll(Чай, Яблука): " + map);

        System.out.println("remove(Кава): " + map.remove("Кава"));
        System.out.println("size: " + map.size());

        System.out.println("\nentrySet (знижка 10% на все, дорожче 50 грн):");
        for (Map.Entry<String, Product> entry : map.entrySet()) {
            Product product = entry.getValue();
            if (product.getPrice() > 50) {
                Product discounted = new Product(product.getName(), product.getCategory(),
                        product.getPrice(), product.getQuantity());
                discounted.applyDiscount(10);
                entry.setValue(discounted);
            }
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        map.clear();
        System.out.println("clear: " + map + ", size: " + map.size());
    }
}
