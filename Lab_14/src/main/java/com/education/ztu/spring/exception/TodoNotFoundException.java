package com.education.ztu.spring.exception;

/**
 * Виняток: завдання з таким id немає в базі даних.
 */
public class TodoNotFoundException extends RuntimeException {

    private final Long id;

    public TodoNotFoundException(Long id) {
        super("Завдання з id = " + id + " не знайдено");
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
