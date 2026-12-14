package com.education.ztu.game;

public class Schoolar extends Participant {

    public Schoolar(String name, int age) {
        super(name, age);
    }

    @Override
    public Schoolar clone() {
        return (Schoolar) super.clone();
    }

    @Override
    public String toString() {
        return "Schoolar{name='" + getName() + "', age=" + getAge() + "}";
    }
}
