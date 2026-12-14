package com.education.ztu;

/**
 * Завдання 2: потік, створений наслідуванням від Thread.
 */
public class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println(">>> Стан потоку всередині run(): " + getState());
        for (int i = 1; i <= 100; i++) {
            System.out.println(i + ". Я люблю програмувати!!!");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread thread = new MyThread();
        System.out.println("Стан після створення: " + thread.getState());
        System.out.println("Ім'я: " + thread.getName() + ", пріоритет: " + thread.getPriority()
                + ", живий: " + thread.isAlive() + ", демон: " + thread.isDaemon());

        // Ім'я та пріоритет змінюємо до start(), щоб нові значення діяли з першої ітерації
        thread.setName("LoveProgrammingThread");
        thread.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Нове ім'я: " + thread.getName() + ", новий пріоритет: " + thread.getPriority());

        thread.start();
        System.out.println("Стан після start(): " + thread.getState() + ", живий: " + thread.isAlive());

        thread.join();
        System.out.println("Стан після join(): " + thread.getState() + ", живий: " + thread.isAlive());

        Thread main = Thread.currentThread();
        System.out.println("Головний потік: " + main.getName() + ", пріоритет: " + main.getPriority());
    }
}
