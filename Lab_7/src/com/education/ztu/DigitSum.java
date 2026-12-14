package com.education.ztu;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Завдання 7: сума цифр усіх чисел масиву з 1 000 000 елементів —
 * в одному потоці та в пулі з 5 потоків.
 */
public class DigitSum {

    private static final int SIZE = 1_000_000;
    private static final int THREADS = 5;

    public static void main(String[] args) throws Exception {
        int[] numbers = new int[SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            numbers[i] = random.nextInt(1_000_000_000);
        }

        long start = System.currentTimeMillis();
        long single = sumOfDigits(numbers, 0, SIZE);
        long singleTime = System.currentTimeMillis() - start;
        System.out.println("Однопоточно:   сума цифр = " + single + ", час = " + singleTime + " мс");

        start = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        List<Future<Long>> futures = new ArrayList<>();
        int chunk = SIZE / THREADS;
        for (int t = 0; t < THREADS; t++) {
            int from = t * chunk;
            int to = t == THREADS - 1 ? SIZE : from + chunk;
            Callable<Long> task = () -> sumOfDigits(numbers, from, to);
            futures.add(executor.submit(task));
        }
        long multi = 0;
        for (Future<Long> future : futures) {
            multi += future.get();
        }
        executor.shutdown();
        long multiTime = System.currentTimeMillis() - start;
        System.out.println("Багатопоточно: сума цифр = " + multi + ", час = " + multiTime + " мс ("
                + THREADS + " потоків)");
        System.out.println("Результати збігаються: " + (single == multi));
    }

    static long sumOfDigits(int[] numbers, int from, int to) {
        long sum = 0;
        for (int i = from; i < to; i++) {
            int n = numbers[i];
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
        }
        return sum;
    }
}
