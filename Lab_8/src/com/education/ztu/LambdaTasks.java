package com.education.ztu;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Завдання 2 і 3: лямбда-вирази для власного та вбудованих функціональних інтерфейсів.
 */
public class LambdaTasks {

    public static void main(String[] args) {
        System.out.println("--- Завдання 2: Printable ---");
        Printable printable = () -> System.out.println("Лямбда-вираз реалізує метод print()");
        printable.print();

        System.out.println("\n--- Завдання 3a: Predicate ---");
        Predicate<String> isNotEmpty = s -> s != null && !s.isBlank();
        Predicate<String> isNumber = s -> {
            try {
                Double.parseDouble(s.trim());
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        };
        Predicate<String> canBeNumber = isNotEmpty.and(isNumber);
        for (String s : new String[]{"123", "-4.5", " 42 ", "abc", "", "12a", null}) {
            System.out.printf("%-8s -> %b%n", s == null ? "null" : "\"" + s + "\"", canBeNumber.test(s));
        }

        System.out.println("\n--- Завдання 3b: Consumer.andThen ---");
        Consumer<String> start = subject -> System.out.println("Пара «" + subject + "» почалася о 8:30");
        Consumer<String> end = subject -> System.out.println("Пара «" + subject + "» закінчилася о 9:50");
        start.andThen(end).accept("Java");

        System.out.println("\n--- Завдання 3c: Supplier ---");
        Supplier<String> upperSentence = () -> "Лямбда-вирази спрощують код".toUpperCase();
        System.out.println(upperSentence.get());

        System.out.println("\n--- Завдання 3d: Function<String, Integer> ---");
        Function<String, Integer> product = s -> {
            if (s == null || s.isBlank()) {
                return 0;
            }
            int result = 1;
            for (String part : s.trim().split("\\s+")) {
                result *= Integer.parseInt(part);
            }
            return result;
        };
        System.out.println("\"2 3 4 5\" -> " + product.apply("2 3 4 5"));
        System.out.println("\"10  -2 7\" -> " + product.apply("10  -2 7"));
        System.out.println("\"\" -> " + product.apply(""));
    }
}
