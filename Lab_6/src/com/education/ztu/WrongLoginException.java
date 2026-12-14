package com.education.ztu;

/**
 * Виняток, що сигналізує про некоректний логін.
 */
public class WrongLoginException extends Exception {

    public WrongLoginException() {
        super();
    }

    public WrongLoginException(String message) {
        super(message);
    }
}
