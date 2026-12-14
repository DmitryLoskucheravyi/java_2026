package com.education.ztu.game;

import java.io.Serial;

/**
 * Учасник ліги «студент».
 *
 * @author Лоскучерявий Д. В.
 * @version 2.0
 */
public class Student extends Participant {

    @Serial
    private static final long serialVersionUID = -4123546702135698214L;

    /** Конструктор без аргументів для десеріалізації з JSON. */
    protected Student() {
    }

    /**
     * @param name ім'я учасника
     * @param age  вік учасника
     */
    public Student(String name, int age) {
        super(name, age);
    }

    @Override
    public Student clone() {
        return (Student) super.clone();
    }
}
