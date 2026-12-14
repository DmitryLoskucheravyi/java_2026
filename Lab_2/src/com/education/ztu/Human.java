package com.education.ztu;

/**
 * Базова поведінка будь-якої людини.
 */
public interface Human {

    void sayFullName();

    void sayAge();

    void sayLocation();

    void sayGender();

    String getFullInfo();

    default void whoIAm() {
        System.out.println("Я — людина (" + getClass().getSimpleName() + ")");
    }
}
