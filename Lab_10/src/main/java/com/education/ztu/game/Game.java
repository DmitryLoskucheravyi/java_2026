package com.education.ztu.game;

import org.apache.logging.log4j.LogManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Демонстрація гри між командами з логуванням на всіх рівнях.
 * <p>
 * У SLF4J немає рівня FATAL, тому для нього використано логер Log4j2 напряму.
 *
 * @author Лоскучерявий Д. В.
 * @version 2.0
 */
public class Game {

    private static final Logger log = LoggerFactory.getLogger(Game.class);
    private static final org.apache.logging.log4j.Logger log4j = LogManager.getLogger(Game.class);

    /**
     * Створює команди, додає учасників і проводить ігри.
     *
     * @param args не використовуються
     */
    public static void main(String[] args) {
        log.info("Початок гри");

        Team<Schoolar> dragons = new Team<>("Dragon");
        dragons.addNewParticipant(new Schoolar("Ivan", 13));
        dragons.addNewParticipant(new Schoolar("Mariya", 15));

        Team<Schoolar> clever = new Team<>("Rozumnyky");
        clever.addNewParticipant(new Schoolar("Sergey", 12));
        clever.addNewParticipant(new Schoolar("Olga", 14));

        Team<Student> students = new Team<>("Vpered");
        for (String name : new String[]{"Mykola", "Viktoria", "Taras", "Iryna", "Oleh", "Anna"}) {
            students.addNewParticipant(new Student(name, 20));   // шостий учасник не поміститься → WARN
        }

        dragons.playWith(clever);

        try {
            new Employee("Andriy", -5);
        } catch (IllegalArgumentException e) {
            log.error("Помилка створення учасника: {}", e.getMessage());
        }

        log4j.fatal("Демонстрація рівня FATAL: критична помилка (симуляція)");
        log.info("Кінець гри");
    }
}
