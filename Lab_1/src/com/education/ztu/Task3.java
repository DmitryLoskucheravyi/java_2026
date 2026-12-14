package com.education.ztu;

/**
 * Програма 3: відображення параметрів командного рядка через пробіл.
 * Результат не закінчується пробілом.
 */
public class Task3 {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Параметри командного рядка відсутні");
            return;
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < args.length; i++) {
            result.append(args[i]);
            if (i < args.length - 1) {
                result.append(' ');
            }
        }
        System.out.println(result);
    }
}
