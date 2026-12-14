package com.education.ztu;

/**
 * Завдання 5: те саме, що й завдання 4, але через синхронізований блок.
 */
public class ProgressionBlock implements Runnable {

    /** Спільний об'єкт-монітор для всіх потоків. */
    private static final Object LOCK = new Object();
    private static int result;

    @Override
    public void run() {
        String name = Thread.currentThread().getName();
        synchronized (LOCK) {
            System.out.print(name + ": ");
            result = 1;
            while (result <= ProgressionMethod.LAST) {
                System.out.print(result + " ");
                result += ProgressionMethod.STEP;
                ProgressionMethod.sleep();
            }
            System.out.println();
        }
    }

    /** Для порівняння: без синхронізації потоки змінюють result одночасно і вивід перемішується. */
    static void showRaceCondition() throws InterruptedException {
        Runnable unsafe = () -> {
            for (int i = 0; i < 8; i++) {
                System.out.print(Thread.currentThread().getName().charAt(6) + ":" + result + " ");
                result += ProgressionMethod.STEP;
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };
        result = 1;
        Thread[] threads = {new Thread(unsafe, "Потік-1"), new Thread(unsafe, "Потік-2"), new Thread(unsafe, "Потік-3")};
        for (Thread thread : threads) {
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Без синхронізації (номер потоку:значення):");
        showRaceCondition();

        System.out.println("\nЗ синхронізованим блоком:");
        Thread[] threads = new Thread[3];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new ProgressionBlock(), "Потік-" + (i + 1));
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
