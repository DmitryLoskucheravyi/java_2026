package com.education.ztu;

import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalInt;

/**
 * Завдання 6: Optional та його методи.
 */
public class OptionalTask {

    public static void main(String[] args) {
        int[] numbers = {17, 4, 42, -8, 23};
        int[] empty = {};

        System.out.println("Масив " + Arrays.toString(numbers) + " -> " + findMax(numbers));
        System.out.println("Масив " + Arrays.toString(empty) + " -> " + findMax(empty));

        OptionalInt max = Arrays.stream(numbers).max();
        System.out.println("\nisPresent(): " + max.isPresent());
        max.ifPresent(value -> System.out.println("ifPresent(): максимум = " + value));

        Optional<String> missing = Optional.empty();
        System.out.println("orElseGet(): " + missing.orElseGet(() -> "значення за замовчуванням"));
        System.out.println("Optional.ofNullable(null).map(...).orElse(...): "
                + Optional.ofNullable((String) null).map(String::length).map(String::valueOf).orElse("порожньо"));
    }

    static String findMax(int[] numbers) {
        return Arrays.stream(numbers)
                .boxed()
                .max(Integer::compare)
                .map(String::valueOf)
                .orElse("Числа відсутні");
    }
}
