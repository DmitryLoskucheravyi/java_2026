package com.education.ztu;

/**
 * Абстрактна людина з основними персональними даними.
 */
public abstract class Person implements Human {

    protected String firstName;
    protected String lastName;
    protected int age;
    protected Gender gender;
    protected Location location;

    // Блок ініціалізації: значення за замовчуванням для конструктора без аргументів.
    // Виконується перед тілом будь-якого конструктора, тому конструктор з аргументами їх перезаписує.
    {
        firstName = "Невідомо";
        lastName = "Невідомо";
        age = 18;
        gender = Gender.MALE;
        location = Location.ZHYTOMYR;
    }

    public Person() {
    }

    public Person(String firstName, String lastName, int age, Gender gender, Location location) {
        this.firstName = firstName;
        this.lastName = lastName;
        setAge(age);
        this.gender = gender;
        this.location = location;
    }

    public abstract String getOccupation();

    @Override
    public void sayFullName() {
        System.out.println("Мене звати " + getFullName());
    }

    @Override
    public void sayAge() {
        System.out.println("Мені " + age + " р.");
    }

    @Override
    public void sayLocation() {
        System.out.println("Я живу в місті " + location.getTitle());
    }

    @Override
    public void sayGender() {
        System.out.println("Моя стать — " + gender.getTitle());
    }

    @Override
    public String getFullInfo() {
        return getFullName() + ", " + age + " р., " + gender.getTitle() + ", " + location.getTitle()
                + ", заняття: " + getOccupation();
    }

    /** Власний метод: чи є людина повнолітньою. */
    public boolean isAdult() {
        return age >= 18;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Некоректний вік: " + age);
        }
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
