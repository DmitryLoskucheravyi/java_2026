package com.education.ztu.game;

public class Game {
    public static void main(String[] args) {
        Schoolar schoolar1 = new Schoolar("Ivan", 13);
        Schoolar schoolar2 = new Schoolar("Mariya", 15);
        Student student1 = new Student("Mykola", 20);
        Student student2 = new Student("Viktoria", 21);
        Employee employee1 = new Employee("Andriy", 28);
        Employee employee2 = new Employee("Oksana", 25);

        Team<Schoolar> scollarTeam = new Team<>("Dragon");
        scollarTeam.addNewParticipant(schoolar1);
        scollarTeam.addNewParticipant(schoolar2);
        // Помилка компіляції: до команди школярів не можна додати студента чи працівника
        // scollarTeam.addNewParticipant(student1);
        // scollarTeam.addNewParticipant(employee1);

        Team<Student> studentTeam = new Team<>("Vpered");
        studentTeam.addNewParticipant(student1);
        studentTeam.addNewParticipant(student2);

        Team<Employee> employeeTeam = new Team<>("Robotyagi");
        employeeTeam.addNewParticipant(employee1);
        employeeTeam.addNewParticipant(employee2);

        // Помилка компіляції: рядок не є учасником (Team<String> не задовольняє T extends Participant)
        // Team<String> anotherTeam = new Team<>("Fantaziya");
        // anotherTeam.addNewParticipant("hello");

        Team<Schoolar> scollarTeam2 = new Team<>("Rozumnyky");
        Schoolar schoolar3 = new Schoolar("Sergey", 12);
        Schoolar schoolar4 = new Schoolar("Olga", 14);
        scollarTeam2.addNewParticipant(schoolar3);
        scollarTeam2.addNewParticipant(schoolar4);

        Team<Student> studentTeam2 = new Team<>("Znannya");
        studentTeam2.addNewParticipant(new Student("Taras", 19));
        studentTeam2.addNewParticipant(new Student("Iryna", 22));

        scollarTeam.playWith(scollarTeam2);
        studentTeam.playWith(studentTeam2);
        // Помилка компіляції: команди різних ліг не можуть грати між собою
        // scollarTeam.playWith(employeeTeam);
    }
}
