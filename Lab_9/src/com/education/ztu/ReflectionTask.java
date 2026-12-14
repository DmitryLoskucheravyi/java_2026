package com.education.ztu;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Завдання 3: робота з класом Book методами Reflection API.
 */
public class ReflectionTask {

    public static void main(String[] args) throws ReflectiveOperationException {
        System.out.println("--- Три способи отримати Class ---");
        Class<Book> byLiteral = Book.class;
        Class<? extends Book> byObject = new Book().getClass();
        Class<?> byName = Class.forName("com.education.ztu.Book");
        System.out.println("Book.class:          " + byLiteral.getName());
        System.out.println("obj.getClass():      " + byObject.getName());
        System.out.println("Class.forName(...):  " + byName.getName());
        System.out.println("Один і той самий об'єкт Class: " + (byLiteral == byObject && byObject == byName));

        System.out.println("\n--- Поля (getDeclaredFields) ---");
        for (Field f : byLiteral.getDeclaredFields()) {
            System.out.printf("  %-10s %-8s %s%n", Modifier.toString(f.getModifiers()),
                    f.getType().getSimpleName(), f.getName());
        }

        System.out.println("\n--- Конструктори (getDeclaredConstructors) ---");
        for (Constructor<?> c : byLiteral.getDeclaredConstructors()) {
            System.out.println("  " + Modifier.toString(c.getModifiers()) + " " + byLiteral.getSimpleName()
                    + "(" + params(c.getParameters()) + ")");
        }

        System.out.println("\n--- Методи (getDeclaredMethods) ---");
        Method[] methods = byLiteral.getDeclaredMethods();
        Arrays.sort(methods, (a, b) -> a.getName().compareTo(b.getName()));
        for (Method m : methods) {
            System.out.printf("  %-10s %-8s %s(%s)%n", Modifier.toString(m.getModifiers()),
                    m.getReturnType().getSimpleName(), m.getName(), params(m.getParameters()));
        }

        System.out.println("\n--- Створення екземпляра ---");
        Constructor<Book> constructor = byLiteral.getDeclaredConstructor(String.class, String.class, int.class, int.class);
        Book book = constructor.newInstance("Кобзар", "Тарас Шевченко", 720, 1840);
        System.out.println("newInstance(...): " + book.describe());

        System.out.println("\n--- Виклик методів ---");
        Method describe = byLiteral.getMethod("describe");
        System.out.println("describe(): " + describe.invoke(book));
        Method borrow = byLiteral.getMethod("borrow", String.class);
        System.out.println("borrow(\"Іван\"): " + borrow.invoke(book, "Іван"));
        Method readingDays = byLiteral.getMethod("readingDays", int.class);
        System.out.println("readingDays(30): " + readingDays.invoke(book, 30));
        Method secret = byLiteral.getDeclaredMethod("secret");
        secret.setAccessible(true);
        System.out.println("secret(): " + secret.invoke(book));

        System.out.println("\n--- Робота з приватним полем ---");
        Field pages = byLiteral.getDeclaredField("pages");
        pages.setAccessible(true);   // знімаємо перевірку доступу до private
        System.out.println("pages до зміни: " + pages.getInt(book));
        pages.setInt(book, 752);
        System.out.println("pages після set(752): " + pages.get(book));
        Field available = byLiteral.getDeclaredField("available");
        available.setAccessible(true);
        available.setBoolean(book, true);
        System.out.println("available повернуто в true: " + book.describe());
    }

    private static String params(Parameter[] parameters) {
        return Arrays.stream(parameters)
                .map(p -> p.getType().getSimpleName())
                .collect(Collectors.joining(", "));
    }
}
