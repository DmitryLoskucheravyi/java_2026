package com.education.ztu;

/**
 * Працівник компанії.
 */
public class Employee extends Person {

    private static int counter;

    private String company;
    private String position;
    private Car car;
    private double salary;

    {
        company = "Не визначено";
        position = "стажер";
        salary = 10000;
    }

    public Employee() {
        counter++;
    }

    public Employee(String firstName, String company, Car car) {
        this.firstName = firstName;
        this.company = company;
        this.car = car;
        counter++;
    }

    public Employee(String firstName, String lastName, int age, Gender gender, Location location,
                    String company, String position, Car car) {
        super(firstName, lastName, age, gender, location);
        this.company = company;
        this.position = position;
        this.car = car;
        counter++;
    }

    public static int showCounter() {
        System.out.println("Створено працівників: " + counter);
        return counter;
    }

    @Override
    public String getOccupation() {
        return position + " у компанії " + company;
    }

    @Override
    public String getFullInfo() {
        return super.getFullInfo() + ", авто: " + (car == null ? "немає" : car.getBrand());
    }

    /** Власний метод: підвищення зарплати на вказаний відсоток. */
    public void raiseSalary(double percent) {
        salary += salary * percent / 100;
    }

    /** Власний метод: поїхати на роботу. */
    public void goToWork() {
        if (car == null) {
            System.out.println(getFullName() + " їде на роботу громадським транспортом");
            return;
        }
        car.drive(getFullName() + " їде на роботу в " + company);
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
