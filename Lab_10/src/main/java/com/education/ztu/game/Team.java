package com.education.ztu.game;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Команда учасників однієї ліги.
 * <p>
 * Параметр типу {@code T} обмежує склад команди: до команди можна додати лише учасників однієї ліги,
 * і грати можуть лише команди однієї ліги.
 *
 * @param <T> тип учасників команди: {@link Schoolar}, {@link Student} або {@link Employee}
 * @author Лоскучерявий Д. В.
 * @version 2.0
 */
public class Team<T extends Participant> implements Serializable {

    @Serial
    private static final long serialVersionUID = 3284551390261839042L;

    /** Максимальна кількість учасників у команді. */
    public static final int MAX_SIZE = 5;

    private static final Logger log = LoggerFactory.getLogger(Team.class);

    private String name;
    private List<T> participants = new ArrayList<>();

    /** Генератор випадкових чисел не має сенсу зберігати, тому він transient. */
    private transient Random random = new Random();

    /** Конструктор без аргументів для десеріалізації з JSON. */
    public Team() {
    }

    /**
     * @param name назва команди
     */
    public Team(String name) {
        this.name = name;
        log.info("Створено команду {}", name);
    }

    /**
     * Конструктор копіювання: глибока копія — кожен учасник клонується.
     *
     * @param other команда, яку копіюємо
     */
    @SuppressWarnings("unchecked")
    public Team(Team<T> other) {
        this.name = other.name;
        for (T participant : other.participants) {
            this.participants.add((T) participant.clone());
        }
        log.debug("Створено глибоку копію команди {} ({} учасників)", name, participants.size());
    }

    /**
     * Глибоке клонування через статичний метод.
     *
     * @param team команда, яку копіюємо
     * @param <T>  тип учасників
     * @return нова команда з клонованими учасниками
     * @see #Team(Team)
     */
    public static <T extends Participant> Team<T> deepCopy(Team<T> team) {
        return new Team<>(team);
    }

    /**
     * Додає учасника до команди.
     *
     * @param participant новий учасник тієї ж ліги
     * @return {@code true}, якщо учасника додано; {@code false}, якщо команда вже повна
     */
    public boolean addNewParticipant(T participant) {
        if (participants.size() >= MAX_SIZE) {
            log.warn("Команда {} повна, учасника {} не додано", name, participant.getName());
            return false;
        }
        participants.add(participant);
        log.info("До команди {} додано учасника {}", name, participant.getName());
        return true;
    }

    /**
     * Проводить гру з іншою командою тієї ж ліги. Кожен учасник отримує випадкову кількість очок,
     * перемагає команда з більшою сумою.
     *
     * @param team суперник
     * @return назва команди-переможця
     */
    public String playWith(Team<T> team) {
        log.info("Гра: {} проти {}", name, team.name);
        int myScore = play();
        int otherScore = team.play();
        log.debug("Рахунок {}:{} = {}:{}", name, team.name, myScore, otherScore);
        String winnerName = myScore >= otherScore ? this.name : team.name;
        log.info("Переможець — команда {}", winnerName);
        return winnerName;
    }

    private int play() {
        if (random == null) {
            random = new Random();   // після десеріалізації transient-поле дорівнює null
        }
        int total = 0;
        for (T participant : participants) {
            int points = random.nextInt(10) + 1;
            participant.addScore(points);
            total += points;
        }
        return total;
    }

    /** @return назва команди */
    public String getName() {
        return name;
    }

    /** @return список учасників */
    public List<T> getParticipants() {
        return participants;
    }

    /** @param name нова назва команди */
    public void setName(String name) {
        this.name = name;
    }

    /** @param participants новий список учасників */
    public void setParticipants(List<T> participants) {
        this.participants = participants;
    }

    @Override
    public String toString() {
        return "Team{name='" + name + "', participants=" + participants + "}";
    }
}
