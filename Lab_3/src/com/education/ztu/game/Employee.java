package com.education.ztu.game;

public class Employee extends Participant {

    public Employee(String name, int age) {
        super(name, age);
    }

    @Override
    public Employee clone() {
        return (Employee) super.clone();
    }

    @Override
    public String toString() {
        return "Employee{name='" + getName() + "', age=" + getAge() + "}";
    }
}
