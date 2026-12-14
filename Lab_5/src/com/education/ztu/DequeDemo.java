package com.education.ztu;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

import static com.education.ztu.Products.*;

/**
 * Завдання 4: черга ArrayDeque.
 */
public class DequeDemo {

    public static void main(String[] args) {
        Deque<Product> deque = new ArrayDeque<>();

        deque.push(MILK);          // на початок (як у стек)
        deque.push(BREAD);
        System.out.println("push(Молоко), push(Хліб): " + deque);
        deque.offerLast(CHEESE);   // у кінець
        deque.offerFirst(TEA);
        deque.addLast(APPLE);
        System.out.println("offerLast(Сир), offerFirst(Чай), addLast(Яблука): " + deque);

        System.out.println("getFirst: " + deque.getFirst());
        System.out.println("peekFirst: " + deque.peekFirst() + ", peekLast: " + deque.peekLast());

        System.out.println("pop: " + deque.pop() + " -> " + deque);
        System.out.println("removeLast: " + deque.removeLast() + " -> " + deque);
        System.out.println("pollLast: " + deque.pollLast() + " -> " + deque);
        System.out.println("pollFirst: " + deque.pollFirst() + " -> " + deque);
        System.out.println("size: " + deque.size() + ", contains(Молоко): " + deque.contains(MILK));

        deque.clear();
        System.out.println("\nПорожня черга: " + deque + ", isEmpty: " + deque.isEmpty());
        System.out.println("peekLast: " + deque.peekLast() + ", pollLast: " + deque.pollLast()
                + " — повертають null");
        try {
            deque.getFirst();
        } catch (NoSuchElementException e) {
            System.out.println("getFirst на порожній черзі -> NoSuchElementException");
        }
        try {
            deque.removeLast();
        } catch (NoSuchElementException e) {
            System.out.println("removeLast на порожній черзі -> NoSuchElementException");
        }
    }
}
