package com.education.ztu;

import java.util.Comparator;
import java.util.TreeSet;

import static com.education.ztu.Products.*;

/**
 * Завдання 5: множина TreeSet, впорядкована за ціною товару.
 */
public class SetDemo {

    public static void main(String[] args) {
        TreeSet<Product> set = new TreeSet<>(Comparator.comparingDouble(Product::getPrice));

        set.add(MILK);
        set.add(BREAD);
        set.add(CHEESE);
        set.add(APPLE);
        set.add(COFFEE);
        set.add(TEA);
        System.out.println("add (впорядковано за ціною): " + set);
        System.out.println("add(Хліб) ще раз: " + set.add(BREAD) + " — дублікат не додається");

        System.out.println("first: " + set.first() + ", last: " + set.last());

        // «шуканий» товар — лише ціна має значення для компаратора
        Product price50 = new Product("Ціна 50", "-", 50, 0);
        Product price89 = new Product("Ціна 89", "-", 89, 0);
        System.out.println("headSet(< 50 грн): " + set.headSet(price50));
        System.out.println("tailSet(>= 50 грн): " + set.tailSet(price50));
        System.out.println("subSet(35..189.9): " + set.subSet(APPLE, CHEESE));

        System.out.println("ceiling(50) — найменший >= 50: " + set.ceiling(price50));
        System.out.println("floor(50) — найбільший <= 50: " + set.floor(price50));
        System.out.println("higher(89) — строго більший: " + set.higher(price89));
        System.out.println("lower(89) — строго менший: " + set.lower(price89));
        System.out.println("ceiling(89) — 89 є в множині: " + set.ceiling(price89));

        System.out.println("descendingSet: " + set.descendingSet());
        System.out.println("pollFirst: " + set.pollFirst() + ", pollLast: " + set.pollLast());
        System.out.println("Після pollFirst/pollLast: " + set);
    }
}
