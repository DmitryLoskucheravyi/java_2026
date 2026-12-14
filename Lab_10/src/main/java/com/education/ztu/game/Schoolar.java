package com.education.ztu.game;

import java.io.Serial;

/**
 * Учасник ліги «школяр».
 *
 * @author Лоскучерявий Д. В.
 * @version 2.0
 */
public class Schoolar extends Participant {

    @Serial
    private static final long serialVersionUID = 6157282950128462377L;

    /** Конструктор без аргументів для десеріалізації з JSON. */
    protected Schoolar() {
    }

    /**
     * @param name ім'я учасника
     * @param age  вік учасника
     */
    public Schoolar(String name, int age) {
        super(name, age);
    }

    @Override
    public Schoolar clone() {
        return (Schoolar) super.clone();
    }
}
