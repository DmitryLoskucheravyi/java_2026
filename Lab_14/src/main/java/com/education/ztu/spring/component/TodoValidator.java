package com.education.ztu.spring.component;

import org.springframework.stereotype.Component;

/**
 * Перевіряє й нормалізує текст завдання. Звичайний компонент Spring (@Component),
 * який контейнер створює сам і впроваджує в TodoService.
 */
@Component
public class TodoValidator {

    private static final int MAX_LENGTH = 255;

    /**
     * @return текст без зайвих пропусків
     * @throws IllegalArgumentException якщо текст порожній або задовгий
     */
    public String normalize(String text) {
        String normalized = text == null ? "" : text.trim().replaceAll("\\s+", " ");
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("Текст завдання не може бути порожнім");
        }
        if (normalized.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("Текст завдання довший за " + MAX_LENGTH + " символів");
        }
        return normalized;
    }
}
