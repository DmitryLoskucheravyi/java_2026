package com.education.ztu;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Завдання 4: анотація-обмеження для числового поля, яку перевіряє Validator.
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Range {

    int min() default 0;

    int max() default Integer.MAX_VALUE;
}
