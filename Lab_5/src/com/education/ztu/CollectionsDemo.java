package com.education.ztu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import static com.education.ztu.Products.*;

/**
 * Завдання 6: утилітний клас Collections.
 */
public class CollectionsDemo {

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(MILK, BREAD, CHEESE, APPLE, COFFEE, TEA, MILK);
        System.out.println("Arrays.asList: " + products);
        try {
            products.add(BANANA);
        } catch (UnsupportedOperationException e) {
            System.out.println("Arrays.asList має фіксований розмір: add -> UnsupportedOperationException");
        }

        Collections.sort(products);
        System.out.println("sort (за назвою): " + products);

        System.out.println("binarySearch(Кава): " + Collections.binarySearch(products, COFFEE));
        System.out.println("binarySearch(Банани): " + Collections.binarySearch(products, BANANA)
                + " (від'ємне — елемента немає, -(точка вставки) - 1)");

        Collections.reverse(products);
        System.out.println("reverse: " + products);
        Collections.shuffle(products, new Random(42));
        System.out.println("shuffle: " + products);

        System.out.println("max (за назвою): " + Collections.max(products));
        System.out.println("min (за ціною): " + Collections.min(products, Comparator.comparingDouble(Product::getPrice)));

        List<Product> destination = new ArrayList<>(Collections.nCopies(products.size() + 2, BANANA));
        Collections.copy(destination, products);
        System.out.println("copy у список з " + destination.size() + " елементів: " + destination);

        Collections.rotate(products, 2);
        System.out.println("rotate(2): " + products);

        System.out.println("frequency(Молоко): " + Collections.frequency(products, MILK));

        List<Product> filled = new ArrayList<>(products);
        Collections.fill(filled, TEA);
        System.out.println("fill(Чай) на копії: " + filled);

        Collection<Product> checked = Collections.checkedCollection(new ArrayList<>(), Product.class);
        checked.add(COFFEE);
        try {
            ((Collection) checked).add("не товар");   // raw-тип обходить перевірку компілятора
        } catch (ClassCastException e) {
            System.out.println("checkedCollection: додавання String -> ClassCastException");
        }
        System.out.println("checkedCollection: " + checked);
    }
}
