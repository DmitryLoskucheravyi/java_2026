package com.education.ztu;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Завдання 2: робота з регулярними виразами.
 */
public class RegexTask {

    static final String TEXT = """
            1. Коваленко Іван Петрович, дата народження: 12.03.1990, вік: 36, посада: Java-розробник, досвід: 8 років, адреса: м. Житомир, вул. Київська, 15, email: ivan.kovalenko@company.ua, телефон: +380 67 123 45 67
            2. Шевчук Олена Андріївна, дата народження: 05.11.1995, вік: 30, посада: тестувальник, досвід: 5 років, адреса: м. Київ, просп. Перемоги, 3, email: olena_shevchuk@gmail.com, телефон: (093)456-78-90
            3. Бондар Андрій Миколайович, дата народження: 20.05.1988, вік: 38, посада: тімлід, досвід: 12 років, адреса: м. Житомир, вул. Пушкінська, 7, email: a.bondar@company.ua, телефон: 067-234-56-78
            4. Мельник Ірина Олегівна, дата народження: 30.01.2000, вік: 26, посада: дизайнер, досвід: 3 роки, адреса: м. Вінниця, вул. Соборна, 21, email: iryna.melnyk@ukr.net, телефон: +380501112233
            5. Ткаченко Сергій Іванович, дата народження: 14.07.1992, вік: 34, посада: DevOps-інженер, досвід: 9 років, адреса: м. Рівне, вул. Чорновола, 9, email: s.tkachenko@company.ua, телефон: +380 63 765 43 21
            6. Кравченко Марія Василівна, дата народження: 02.09.1998, вік: 28, посада: аналітик, досвід: 4 роки, адреса: м. Житомир, вул. Велика Бердичівська, 40, email: maria.kravchenko@gmail.com, телефон: (097)321-54-76
            7. Олійник Дмитро Сергійович, дата народження: 25.12.2001, вік: 24, посада: стажер, досвід: 1 рік, адреса: м. Київ, вул. Хрещатик, 1, email: d.oliinyk@company.ua, телефон: 096-111-22-33
            """;

    /** Телефони: +380 67 123 45 67, +380501112233, (093)456-78-90, 067-234-56-78. */
    static final Pattern PHONE = Pattern.compile(
            "\\+380\\s?\\d{2}\\s?\\d{3}\\s?\\d{2}\\s?\\d{2}|\\(0\\d{2}\\)\\d{3}-\\d{2}-\\d{2}|0\\d{2}-\\d{3}-\\d{2}-\\d{2}");
    static final Pattern EMAIL = Pattern.compile("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[a-z]{2,}");
    static final Pattern DATE = Pattern.compile("\\b(\\d{2})\\.(\\d{2})\\.(\\d{4})\\b");

    public static void main(String[] args) {
        System.out.println("Телефони:");
        printMatches(PHONE, TEXT);
        System.out.println("\nEmail-адреси:");
        printMatches(EMAIL, TEXT);

        String text = DATE.matcher(TEXT).replaceAll("$3-$2-$1");
        System.out.println("\nДати народження після зміни формату dd.MM.yyyy -> yyyy-MM-dd:");
        printMatches(Pattern.compile("\\d{4}-\\d{2}-\\d{2}"), text);

        Map<String, String> promotions = new LinkedHashMap<>();
        promotions.put("Шевчук Олена Андріївна", "QA-лід");
        promotions.put("Мельник Ірина Олегівна", "старший дизайнер");
        promotions.put("Олійник Дмитро Сергійович", "Java-розробник");
        for (Map.Entry<String, String> e : promotions.entrySet()) {
            // (?m) — ^ відповідає початку кожного рядка; група 1 — усе від ПІБ до слова «посада: »
            Pattern position = Pattern.compile("(?m)^(\\d+\\. " + Pattern.quote(e.getKey()) + ".*?посада: )[^,]+");
            text = position.matcher(text).replaceFirst("$1" + Matcher.quoteReplacement(e.getValue()));
        }

        System.out.println("\nТекст після змін:");
        System.out.print(text);
    }

    private static void printMatches(Pattern pattern, String text) {
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) {
            System.out.println("  " + (++count) + ") " + matcher.group());
        }
    }
}
