package com.education.ztu.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Команда учасників однієї ліги: T — Schoolar, Student або Employee.
 */
public class Team<T extends Participant> {
    private String name;
    private List<T> participants = new ArrayList<>();

    public Team(String name) {
        this.name = name;
    }

    /**
     * Конструктор копіювання: глибока копія — кожен учасник клонується.
     */
    @SuppressWarnings("unchecked")
    public Team(Team<T> other) {
        this.name = other.name;
        for (T participant : other.participants) {
            this.participants.add((T) participant.clone());
        }
    }

    /** Глибоке клонування через статичний метод. */
    public static <T extends Participant> Team<T> deepCopy(Team<T> team) {
        return new Team<>(team);
    }

    public void addNewParticipant(T participant) {
        participants.add(participant);
        System.out.println("To the team " + name + " was added participant " + participant.getName());
    }

    /** Грати можна лише з командою тієї ж ліги — це гарантує тип Team<T>. */
    public void playWith(Team<T> team) {
        String winnerName;
        Random random = new Random();
        int i = random.nextInt(2);
        if (i == 0) {
            winnerName = this.name;
        } else {
            winnerName = team.name;
        }
        System.out.println("The team " + winnerName + " is winner!");
    }

    public String getName() {
        return name;
    }

    public List<T> getParticipants() {
        return participants;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParticipants(List<T> participants) {
        this.participants = participants;
    }

    @Override
    public String toString() {
        return "Team{name='" + name + "', participants=" + participants + "}";
    }
}
