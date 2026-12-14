package com.education.ztu;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Завдання 4: читання власних анотацій @Info та @Range через рефлексію.
 */
public class AnnotationTask {

    public static void main(String[] args) throws IllegalAccessException {
        Class<Book> type = Book.class;

        System.out.println("--- @Info на класі ---");
        if (type.isAnnotationPresent(Info.class)) {
            print(type.getSimpleName(), type.getAnnotation(Info.class));
        }

        System.out.println("\n--- @Info на методах ---");
        for (Method m : type.getDeclaredMethods()) {
            Info info = m.getAnnotation(Info.class);
            if (info != null) {
                print(m.getName() + "()", info);
            }
        }

        System.out.println("\n--- Перевірка полів за @Range ---");
        Book valid = new Book("Тіні забутих предків", "Михайло Коцюбинський", 120, 1911);
        Book invalid = new Book("Книга з помилками", "Невідомий", 0, 3000);
        for (Book book : new Book[]{valid, invalid}) {
            List<String> errors = validate(book);
            System.out.println(book.describe() + " -> " + (errors.isEmpty() ? "коректна" : errors));
        }
    }

    private static void print(String target, Info info) {
        System.out.println(target + ": author=" + info.author() + ", description=" + info.description()
                + ", version=" + info.version() + ", tags=" + Arrays.toString(info.tags()));
    }

    /** Простий валідатор: перевіряє всі int-поля, позначені @Range. */
    static List<String> validate(Object object) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        for (Field field : object.getClass().getDeclaredFields()) {
            Range range = field.getAnnotation(Range.class);
            if (range == null) {
                continue;
            }
            field.setAccessible(true);
            int value = field.getInt(object);
            if (value < range.min() || value > range.max()) {
                errors.add(field.getName() + "=" + value + " поза межами [" + range.min() + ".." + range.max() + "]");
            }
        }
        return errors;
    }
}
