package com.education.ztu;

import java.util.Arrays;

/**
 * Студент університету.
 */
public class Student extends Person {

    private static int counter;

    private String university;
    private String speciality;
    private int course;
    private int[] grades;

    {
        university = "Житомирська політехніка";
        speciality = "Не визначено";
        course = 1;
        grades = new int[0];
    }

    public Student() {
        counter++;
    }

    public Student(String firstName, int course, String speciality) {
        this.firstName = firstName;
        this.course = course;
        this.speciality = speciality;
        counter++;
    }

    public Student(String firstName, String lastName, int age, Gender gender, Location location,
                   String university, int course, String speciality) {
        super(firstName, lastName, age, gender, location);
        this.university = university;
        this.course = course;
        this.speciality = speciality;
        counter++;
    }

    public static int showCounter() {
        System.out.println("Створено студентів: " + counter);
        return counter;
    }

    @Override
    public String getOccupation() {
        return "студент " + course + " курсу (" + speciality + ")";
    }

    @Override
    public String getFullInfo() {
        return super.getFullInfo() + ", ЗВО: " + university;
    }

    @Override
    public void whoIAm() {
        System.out.println("Я — студент, навчаюсь у " + university);
    }

    /** Власний метод: додати оцінку (від 0 до 100). */
    public void addGrade(int grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Оцінка має бути від 0 до 100");
        }
        grades = Arrays.copyOf(grades, grades.length + 1);
        grades[grades.length - 1] = grade;
    }

    /** Власний метод: середній бал. */
    public double getAverageGrade() {
        return Arrays.stream(grades).average().orElse(0);
    }

    /** Власний метод: перехід на наступний курс. */
    public void nextCourse() {
        if (course < 6) {
            course++;
        }
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }
}
