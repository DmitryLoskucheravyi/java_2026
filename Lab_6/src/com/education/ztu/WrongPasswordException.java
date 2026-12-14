package com.education.ztu;

/**
 * Виняток, що сигналізує про некоректний пароль.
 */
public class WrongPasswordException extends Exception {

    public WrongPasswordException() {
        super();
    }

    public WrongPasswordException(String message) {
        super(message);
    }
}
