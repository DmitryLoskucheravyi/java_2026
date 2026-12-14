package com.education.ztu;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

/**
 * Завдання 6: робота з датами (java.time.LocalDateTime).
 */
public class DateTasks {

    private static final Locale UA = new Locale("uk", "UA");
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    public static void main(String[] args) {
        LocalDateTime labStart = LocalDateTime.of(2026, 10, 30, 8, 30, 0);
        System.out.println("Початок лабораторної: " + labStart.format(FORMAT));
        System.out.println("День тижня: " + labStart.getDayOfWeek().getDisplayName(TextStyle.FULL, UA));
        System.out.println("День у році: " + labStart.getDayOfYear());
        System.out.println("Місяць: " + labStart.getMonth().getDisplayName(TextStyle.FULL_STANDALONE, UA)
                + " (" + labStart.getMonthValue() + ")");
        System.out.println("Рік: " + labStart.getYear());
        System.out.println("Години: " + labStart.getHour());
        System.out.println("Хвилини: " + labStart.getMinute());
        System.out.println("Секунди: " + labStart.getSecond());
        System.out.println("Рік високосний: " + labStart.toLocalDate().isLeapYear());

        LocalDateTime now = LocalDateTime.now();
        System.out.println("\nПоточний час: " + now.format(FORMAT));
        System.out.println("Поточний час після початку лабораторної (isAfter): " + now.isAfter(labStart));
        System.out.println("Поточний час до початку лабораторної (isBefore): " + now.isBefore(labStart));

        LocalDateTime changed = labStart.plusDays(7).withHour(10).withMinute(0).minusMonths(1).plusSeconds(45);
        System.out.println("\nЗмінена дата (plusDays(7), withHour(10), withMinute(0), minusMonths(1), plusSeconds(45)): "
                + changed.format(FORMAT));
        System.out.println("Наступна пара (+1 год 40 хв): " + labStart.plusHours(1).plusMinutes(40).format(FORMAT));
        System.out.println("Та сама дата у 2028 році (withYear) — рік високосний? " + labStart.withYear(2028).toLocalDate().isLeapYear());
    }
}
