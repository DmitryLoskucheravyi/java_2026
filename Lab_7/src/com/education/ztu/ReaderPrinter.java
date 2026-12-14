package com.education.ztu;

import java.util.Scanner;

/**
 * Завдання 6: потоки Reader і Printer, що взаємодіють через wait()/notify().
 * Reader зчитує рядок з консолі, передає його Printer і засинає на 1 секунду;
 * Printer виводить отриманий рядок. Робота завершується командою exit.
 */
public class ReaderPrinter {

    /** Спільна змінна, яка водночас є об'єктом синхронізації. */
    static class Message {
        private String text;
        private boolean hasNew;
        private boolean finished;
    }

    public static void main(String[] args) throws InterruptedException {
        Message message = new Message();

        Thread reader = new Thread(() -> {
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.print("Reader → введіть рядок (exit — вихід): ");
                String line = scanner.hasNextLine() ? scanner.nextLine() : "exit";
                synchronized (message) {
                    message.text = line;
                    message.hasNew = true;
                    message.finished = line.equalsIgnoreCase("exit");
                    message.notify();
                    while (message.hasNew) {   // чекаємо, доки Printer виведе рядок
                        waitOn(message);
                    }
                }
                if (message.finished) {
                    return;
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }, "Reader");

        Thread printer = new Thread(() -> {
            while (true) {
                synchronized (message) {
                    while (!message.hasNew) {   // цикл захищає від хибних пробуджень
                        waitOn(message);
                    }
                    if (message.finished) {
                        System.out.println("Printer → роботу завершено");
                    } else {
                        System.out.println("Printer → отримано рядок «" + message.text + "»");
                    }
                    message.hasNew = false;
                    message.notify();
                    if (message.finished) {
                        return;
                    }
                }
            }
        }, "Printer");

        printer.start();
        reader.start();
        reader.join();
        printer.join();
    }

    private static void waitOn(Object monitor) {
        try {
            monitor.wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
