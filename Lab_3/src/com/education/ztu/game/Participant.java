package com.education.ztu.game;

import java.util.Comparator;
import java.util.Objects;

public abstract class Participant implements Cloneable, Comparable<Participant> {

    /** Порівняння учасників за віком. */
    public static final Comparator<Participant> AGE_COMPARATOR = Comparator.comparingInt(Participant::getAge);

    /** Комбінований компаратор (Java 8): спочатку за іменем, потім за віком. */
    public static final Comparator<Participant> NAME_THEN_AGE_COMPARATOR =
            Comparator.comparing(Participant::getName).thenComparingInt(Participant::getAge);

    private String name;
    private int age;

    public Participant(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Поля name (String — незмінний) та age (примітив) копіюються поверхнево,
     * чого для учасника достатньо.
     */
    @Override
    public Participant clone() {
        try {
            return (Participant) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Participant реалізує Cloneable", e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Participant that = (Participant) o;
        return age == that.age && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass().getSimpleName(), name, age);
    }

    /** Природний порядок — за іменем. */
    @Override
    public int compareTo(Participant other) {
        return name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return "Participant{name='" + name + "', age=" + age + "}";
    }
}
