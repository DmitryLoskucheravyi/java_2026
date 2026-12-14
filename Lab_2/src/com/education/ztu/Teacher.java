package com.education.ztu;

/**
 * Викладач університету.
 */
public class Teacher extends Person {

    private static int counter;

    private String university;
    private String subject;
    private Car car;
    private int experience;

    {
        university = "Житомирська політехніка";
        subject = "Не визначено";
    }

    public Teacher() {
        counter++;
    }

    public Teacher(String firstName, String subject, Car car) {
        this.firstName = firstName;
        this.subject = subject;
        this.car = car;
        counter++;
    }

    public Teacher(String firstName, String lastName, int age, Gender gender, Location location,
                   String university, String subject, Car car) {
        super(firstName, lastName, age, gender, location);
        this.university = university;
        this.subject = subject;
        this.car = car;
        counter++;
    }

    public static int showCounter() {
        System.out.println("Створено викладачів: " + counter);
        return counter;
    }

    @Override
    public String getOccupation() {
        return "викладач дисципліни «" + subject + "»";
    }

    @Override
    public String getFullInfo() {
        return super.getFullInfo() + ", ЗВО: " + university + ", авто: " + (car == null ? "немає" : car.getBrand());
    }

    /** Власний метод: провести пару. */
    public void giveLecture(String topic) {
        System.out.println(getFullName() + " проводить пару з «" + subject + "» на тему «" + topic + "»");
    }

    /** Власний метод: оцінити студента. */
    public void evaluate(Student student, int grade) {
        student.addGrade(grade);
        System.out.println(getFullName() + " поставив(ла) " + grade + " балів студенту " + student.getFullName());
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }
}
