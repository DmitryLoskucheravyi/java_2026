package com.education.ztu;

import com.education.ztu.game.Participant;
import com.education.ztu.game.Student;
import com.education.ztu.game.Team;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Завдання 4: порівняння та сортування учасників.
 */
public class Main2 {

    public static void main(String[] args) {
        Team<Student> team = new Team<>("Vpered");
        team.addNewParticipant(new Student("Viktoria", 21));
        team.addNewParticipant(new Student("Mykola", 23));
        team.addNewParticipant(new Student("Andriy", 19));
        team.addNewParticipant(new Student("Mykola", 18));
        team.addNewParticipant(new Student("Bohdan", 20));

        List<Student> students = new ArrayList<>(team.getParticipants());
        print("Початковий порядок", students);

        Collections.sort(students);
        print("Comparable (compareTo) — за іменем", students);

        students.sort(Participant.AGE_COMPARATOR);
        print("Comparator — за віком", students);

        students.sort(Participant.AGE_COMPARATOR.reversed());
        print("Comparator — за віком у зворотному порядку", students);

        students.sort(Participant.NAME_THEN_AGE_COMPARATOR);
        print("Comparator.comparing(...).thenComparing(...) — за іменем, потім за віком", students);

        Comparator<Participant> byNameLength = (a, b) -> Integer.compare(a.getName().length(), b.getName().length());
        students.sort(byNameLength.thenComparing(Comparator.naturalOrder()));
        print("Лямбда-компаратор — за довжиною імені, потім за іменем", students);

        System.out.println("\ncompareTo: Andriy vs Bohdan = " + new Student("Andriy", 1).compareTo(new Student("Bohdan", 1)));
    }

    private static void print(String title, List<? extends Participant> participants) {
        System.out.println("\n" + title + ":");
        for (Participant p : participants) {
            System.out.println("  " + p);
        }
    }
}
