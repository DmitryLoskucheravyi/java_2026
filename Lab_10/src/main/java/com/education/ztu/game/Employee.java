package com.education.ztu.game;

import java.io.Serial;

/**
 * Учасник ліги «працівник».
 *
 * @author Лоскучерявий Д. В.
 * @version 2.0
 */
public class Employee extends Participant {

    @Serial
    private static final long serialVersionUID = 7741268035519734265L;

    /** Конструктор без аргументів для десеріалізації з JSON. */
    protected Employee() {
    }

    /**
     * @param name ім'я учасника
     * @param age  вік учасника
     */
    public Employee(String name, int age) {
        super(name, age);
    }

    @Override
    public Employee clone() {
        return (Employee) super.clone();
    }
}
