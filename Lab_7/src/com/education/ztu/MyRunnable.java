package com.education.ztu;

/**
 * Завдання 3: друк чисел від 0 до 10000, кратних 10, з підтримкою переривання.
 */
public class MyRunnable implements Runnable {

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        for (int i = 0; i <= 10000; i += 10) {
            if (Thread.currentThread().isInterrupted()) {
                System.out.println(name + ": Розрахунок завершено!!!");
                return;
            }
            System.out.println(name + ": " + i);
            try {
                Thread.sleep(150);   // щоб потік не встиг дійти до 10000 за 2 секунди
            } catch (InterruptedException e) {
                // sleep скидає прапорець переривання, тому відновлюємо його
                Thread.currentThread().interrupt();
            }
        }
        System.out.println(name + ": дійшов до кінця без переривання");
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[3];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new MyRunnable(), "Потік-" + (i + 1));
            threads[i].start();
        }

        Thread.sleep(2000);
        System.out.println("main: минуло 2 секунди, викликаємо interrupt()");
        for (Thread thread : threads) {
            thread.interrupt();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
