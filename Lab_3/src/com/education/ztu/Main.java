package com.education.ztu;

import com.education.ztu.game.Employee;
import com.education.ztu.game.Schoolar;
import com.education.ztu.game.Student;
import com.education.ztu.game.Team;

/**
 * Завдання 3: клонування, equals, hashCode, toString.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== toString ===");
        Student student = new Student("Mykola", 20);
        Schoolar schoolar = new Schoolar("Ivan", 13);
        Employee employee = new Employee("Andriy", 28);
        System.out.println(student);
        System.out.println(schoolar);
        System.out.println(employee);

        System.out.println("\n=== clone() учасника ===");
        Student clone = student.clone();
        System.out.println("Оригінал: " + student + ", копія: " + clone);
        System.out.println("student == clone      : " + (student == clone));
        System.out.println("student.equals(clone) : " + student.equals(clone));
        System.out.println("hashCode оригіналу    : " + student.hashCode());
        System.out.println("hashCode копії        : " + clone.hashCode());
        clone.setName("Mykola-clone");
        System.out.println("Після зміни імені копії: " + student + " / " + clone);
        System.out.println("student.equals(clone) : " + student.equals(clone));

        System.out.println("\n=== equals для різних класів з однаковими даними ===");
        Employee sameDataEmployee = new Employee("Mykola", 20);
        System.out.println(student + " equals " + sameDataEmployee + " : " + student.equals(sameDataEmployee));

        System.out.println("\n=== Поверхнева та глибока копія команди ===");
        Team<Student> team = new Team<>("Vpered");
        team.addNewParticipant(new Student("Mykola", 20));
        team.addNewParticipant(new Student("Viktoria", 21));

        Team<Student> shallow = new Team<>(team.getName());
        shallow.setParticipants(team.getParticipants());   // той самий список і ті самі об'єкти
        Team<Student> deepByMethod = Team.deepCopy(team);    // статичний метод
        Team<Student> deepByConstructor = new Team<>(team);  // конструктор копіювання

        team.getParticipants().get(0).setAge(99);
        System.out.println("Змінили вік першого учасника оригіналу на 99:");
        System.out.println("Оригінал          : " + team);
        System.out.println("Поверхнева копія  : " + shallow);
        System.out.println("deepCopy()        : " + deepByMethod);
        System.out.println("Конструктор копій.: " + deepByConstructor);
        System.out.println("Той самий об'єкт у глибокій копії? "
                + (team.getParticipants().get(0) == deepByMethod.getParticipants().get(0)));
    }
}
