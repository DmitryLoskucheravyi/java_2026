package com.education.ztu;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Завдання 4: власна анотація з описом елемента коду.
 * RUNTIME — анотація зберігається в class-файлі та доступна через рефлексію під час виконання.
 */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Info {

    String author() default "Лоскучерявий Д. В.";

    String description();

    int version() default 1;

    String[] tags() default {};
}
