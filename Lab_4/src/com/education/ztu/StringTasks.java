package com.education.ztu;

/**
 * Завдання 2: методи класу String.
 */
public class StringTasks {

    public static void main(String[] args) {
        process("I learn Java!!!");
    }

    public static void process(String text) {
        System.out.println("Рядок: \"" + text + "\"");
        System.out.println("Останній символ: " + text.charAt(text.length() - 1));
        System.out.println("Закінчується на \"!!!\": " + text.endsWith("!!!"));
        System.out.println("Починається з \"I learn \": " + text.startsWith("I learn "));
        System.out.println("Містить \"Java\": " + text.contains("Java"));

        int javaIndex = text.indexOf("Java");
        System.out.println("Позиція \"Java\": " + javaIndex);

        System.out.println("Заміна 'a' на 'o': " + text.replace('a', 'o'));
        System.out.println("Верхній регістр: " + text.toUpperCase());
        System.out.println("Нижній регістр: " + text.toLowerCase());

        if (javaIndex >= 0) {
            String cut = text.substring(javaIndex, javaIndex + "Java".length());
            String withoutJava = text.substring(0, javaIndex) + text.substring(javaIndex + "Java".length());
            System.out.println("Вирізаний підрядок: " + cut);
            System.out.println("Рядок без \"Java\": " + withoutJava);
        }
        // Рядки незмінні: жоден виклик вище не змінив початковий об'єкт
        System.out.println("Початковий рядок не змінився: \"" + text + "\"");
    }
}
