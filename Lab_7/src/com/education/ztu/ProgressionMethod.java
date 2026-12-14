package com.education.ztu;

/**
 * Завдання 4: арифметична прогресія від 1 до 100 з кроком 1, синхронізований метод.
 */
public class ProgressionMethod implements Runnable {

    static final int LAST = 100;
    static final int STEP = 1;
    static final long PAUSE_MS = 200;

    /** Спільне значення для всіх потоків. */
    private static int result;

    @Override
    public void run() {
        printProgression();
    }

    /**
     * Метод статичний, тому монітором є об'єкт ProgressionMethod.class — один для всіх потоків.
     * Нестатичний synchronized метод блокував би кожен свій екземпляр Runnable окремо і не допоміг би.
     */
    private static synchronized void printProgression() {
        System.out.print(Thread.currentThread().getName() + ": ");
        result = 1;
        while (result <= LAST) {
            System.out.print(result + " ");
            result += STEP;
            sleep();
        }
        System.out.println();
    }

    static void sleep() {
        try {
            Thread.sleep(PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[3];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new ProgressionMethod(), "Потік-" + (i + 1));
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
