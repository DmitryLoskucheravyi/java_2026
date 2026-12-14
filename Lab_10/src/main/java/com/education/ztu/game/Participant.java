package com.education.ztu.game;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serial;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Objects;

/**
 * Учасник гри. Базовий клас для учасників усіх ліг: {@link Schoolar}, {@link Student}, {@link Employee}.
 * <p>
 * Учасників можна клонувати, порівнювати (природний порядок — за іменем) та серіалізувати.
 * Поле {@code score} позначене як {@code transient}: поточні очки в грі не зберігаються.
 *
 * @author Лоскучерявий Д. В.
 * @version 2.0
 * @see Team
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Schoolar.class, name = "schoolar"),
        @JsonSubTypes.Type(value = Student.class, name = "student"),
        @JsonSubTypes.Type(value = Employee.class, name = "employee")
})
public abstract class Participant implements Cloneable, Comparable<Participant>, Serializable {

    @Serial
    private static final long serialVersionUID = -2390185416530823407L;

    private static final Logger log = LoggerFactory.getLogger(Participant.class);

    /** Порівняння учасників за віком. */
    public static final Comparator<Participant> AGE_COMPARATOR = Comparator.comparingInt(Participant::getAge);

    /** Комбінований компаратор: спочатку за іменем, потім за віком. */
    public static final Comparator<Participant> NAME_THEN_AGE_COMPARATOR =
            Comparator.comparing(Participant::getName).thenComparingInt(Participant::getAge);

    private String name;
    private int age;

    /** Очки в поточній грі — тимчасові дані, тому не серіалізуються. */
    private transient int score;

    /** Конструктор без аргументів потрібен для десеріалізації з JSON. */
    protected Participant() {
    }

    /**
     * Створює учасника.
     *
     * @param name ім'я учасника
     * @param age  вік учасника, не може бути від'ємним
     * @throws IllegalArgumentException якщо вік від'ємний
     */
    public Participant(String name, int age) {
        if (age < 0) {
            log.error("Спроба створити учасника {} з від'ємним віком {}", name, age);
            throw new IllegalArgumentException("Вік не може бути від'ємним: " + age);
        }
        this.name = name;
        this.age = age;
        log.trace("Створено учасника {} ({} р.)", name, age);
    }

    /** @return ім'я учасника */
    public String getName() {
        return name;
    }

    /** @return вік учасника */
    public int getAge() {
        return age;
    }

    /** @param name нове ім'я учасника */
    public void setName(String name) {
        this.name = name;
    }

    /** @param age новий вік учасника */
    public void setAge(int age) {
        this.age = age;
    }

    /** @return очки в поточній грі (після десеріалізації — 0) */
    @JsonIgnore
    public int getScore() {
        return score;
    }

    /**
     * Додає очки в поточній грі.
     *
     * @param points кількість очок
     */
    public void addScore(int points) {
        score += points;
        log.debug("{} отримує {} очок, усього {}", name, points, score);
    }

    /**
     * Створює копію учасника. Поля name (незмінний String) та age (примітив) копіюються поверхнево.
     *
     * @return копія учасника того самого класу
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

    /**
     * Природний порядок — за іменем.
     *
     * @param other учасник для порівняння
     * @return від'ємне число, нуль або додатне число
     */
    @Override
    public int compareTo(Participant other) {
        return name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', age=" + age + ", score=" + score + "}";
    }
}
