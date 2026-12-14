package com.education.ztu;

/**
 * Демонстрація ієрархії класів (Завдання 2).
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Створення об'єктів ===");
        Car teacherCar = new Car("Skoda Octavia");
        Car employeeCar = new Car("Toyota Corolla");

        Student defaultStudent = new Student();
        Student student = new Student("Дмитро", "Коваленко", 19, Gender.MALE, Location.ZHYTOMYR,
                "Житомирська політехніка", 3, "Комп'ютерна інженерія");
        Student shortStudent = new Student("Олена", 2, "Інженерія ПЗ");
        Teacher teacher = new Teacher("Ірина", "Мельник", 42, Gender.FEMALE, Location.ZHYTOMYR,
                "Житомирська політехніка", "Java", teacherCar);
        Employee employee = new Employee("Андрій", "Бондар", 28, Gender.MALE, Location.KIEV,
                "SoftServe", "Java Developer", employeeCar);
        Employee defaultEmployee = new Employee();
        shortStudent.setLastName("Шевчук");
        shortStudent.setGender(Gender.FEMALE);

        System.out.println("Студент за замовчуванням (блок ініціалізації): " + defaultStudent.getFullInfo());
        System.out.println("Студент (короткий конструктор): " + shortStudent.getFullInfo());
        System.out.println("Працівник за замовчуванням: " + defaultEmployee.getFullInfo());

        System.out.println("\n=== Методи інтерфейсу Human ===");
        Person[] people = {student, teacher, employee};
        for (Person person : people) {
            person.whoIAm();
            person.sayFullName();
            person.sayAge();
            person.sayGender();
            person.sayLocation();
            System.out.println("Інформація: " + person.getFullInfo());
            System.out.println();
        }

        System.out.println("=== Лічильники створених об'єктів ===");
        Student.showCounter();
        Teacher.showCounter();
        Employee.showCounter();

        System.out.println("\n=== Автомобіль і внутрішній клас Engine ===");
        employee.goToWork();
        Car.Engine engine = employeeCar.getEngine();
        engine.startEngine();
        engine.startEngine();
        System.out.println("Двигун працює? " + employeeCar.engineIsRunning());
        employee.goToWork();
        engine.stopEngine();
        System.out.println("Двигун працює? " + employeeCar.engineIsRunning());

        System.out.println("\n=== Власна функціональність ===");
        teacher.giveLecture("Класи та об'єкти");
        teacher.evaluate(student, 95);
        teacher.evaluate(student, 88);
        System.out.printf("Середній бал %s: %.1f%n", student.getFullName(), student.getAverageGrade());
        student.nextCourse();
        System.out.println("Після переведення: " + student.getOccupation());
        employee.raiseSalary(15);
        System.out.printf("Зарплата після підвищення на 15%%: %.2f грн%n", employee.getSalary());
        System.out.println("Повнолітній " + shortStudent.getFirstName() + "? " + shortStudent.isAdult());

        System.out.println("\n=== Оператор instanceof ===");
        Object[] objects = {student, teacher, employee, teacherCar, "рядок"};
        for (Object obj : objects) {
            System.out.printf("%-15s Human: %-5b Person: %-5b Student: %-5b Teacher: %-5b Employee: %b%n",
                    obj.getClass().getSimpleName(), obj instanceof Human, obj instanceof Person,
                    obj instanceof Student, obj instanceof Teacher, obj instanceof Employee);
        }
        for (Person person : people) {
            if (person instanceof Teacher t) {
                System.out.println(t.getFullName() + " викладає " + t.getSubject());
            } else if (person instanceof Employee e) {
                System.out.println(e.getFullName() + " працює в " + e.getCompany());
            } else if (person instanceof Student s) {
                System.out.println(s.getFullName() + " навчається на " + s.getCourse() + " курсі");
            }
        }
    }
}
