package com.education.ztu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import static com.education.ztu.Products.*;

/**
 * Завдання 3: динамічний масив ArrayList.
 */
public class ListDemo {

    public static void main(String[] args) {
        List<Product> list = new ArrayList<>();

        list.add(MILK);
        list.add(BREAD);
        list.add(0, CHEESE);
        System.out.println("add: " + list);

        list.addAll(Arrays.asList(APPLE, COFFEE, BREAD));
        System.out.println("addAll: " + list);

        System.out.println("get(1): " + list.get(1));
        System.out.println("indexOf(Хліб): " + list.indexOf(BREAD));
        System.out.println("lastIndexOf(Хліб): " + list.lastIndexOf(BREAD));

        System.out.print("iterator (видаляємо товари дешевші за 30 грн): ");
        Iterator<Product> iterator = list.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getPrice() < 30) {
                iterator.remove();
            }
        }
        System.out.println(list);

        ListIterator<Product> listIterator = list.listIterator();
        System.out.print("listIterator вперед: ");
        while (listIterator.hasNext()) {
            int index = listIterator.nextIndex();
            System.out.print(index + "=" + listIterator.next().getName() + " ");
        }
        System.out.print("\nlistIterator назад: ");
        while (listIterator.hasPrevious()) {
            Product product = listIterator.previous();
            System.out.print(product.getName() + " ");
            if (product == APPLE) {
                listIterator.set(BANANA);   // заміна поточного елемента під час обходу
            }
        }
        System.out.println("\nпісля listIterator.set (Яблука -> Банани): " + list);

        list.add(TEA);
        list.remove(0);
        System.out.println("add(Чай), remove(0): " + list);
        System.out.println("remove(Кава): " + list.remove(COFFEE) + " -> " + list);

        list.set(0, CHEESE);
        System.out.println("set(0, Сир): " + list);

        list.addAll(Arrays.asList(COFFEE, MILK, APPLE));
        list.sort(Comparator.comparingDouble(Product::getPrice));
        System.out.println("sort за ціною: " + list);
        list.sort(null);
        System.out.println("sort за назвою (Comparable): " + list);

        List<Product> subList = list.subList(1, 4);
        System.out.println("subList(1, 4): " + subList);

        System.out.println("contains(Чай): " + list.contains(TEA) + ", contains(Хліб): " + list.contains(BREAD));
        System.out.println("size: " + list.size() + ", isEmpty: " + list.isEmpty());

        List<Product> copy = new ArrayList<>(list);
        copy.retainAll(Arrays.asList(MILK, TEA, BREAD));
        System.out.println("retainAll(Молоко, Чай, Хліб): " + copy);

        Product[] array = list.toArray(new Product[0]);
        System.out.println("toArray: " + array.length + " елементів, перший — " + array[0]);

        list.clear();
        System.out.println("clear: " + list + ", isEmpty: " + list.isEmpty());
    }
}
