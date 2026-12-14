package com.education.ztu;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Formatter;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Завдання 5: чек трьома мовами (Locale + ResourceBundle + NumberFormat).
 * Тексти беруться з файлів resources/data_*.properties.
 */
public class I18nReceipt {

    private static final String LINE = "=".repeat(62);

    public static void main(String[] args) {
        Receipt receipt = Receipt.sample(LocalDateTime.now());
        Locale[] locales = {new Locale("uk", "UA"), Locale.US, new Locale("pl", "PL")};
        for (Locale locale : locales) {
            System.out.println(format(receipt, locale));
        }
    }

    public static String format(Receipt receipt, Locale locale) {
        ResourceBundle bundle = ResourceBundle.getBundle("data", locale);
        NumberFormat currency = NumberFormat.getCurrencyInstance(locale);
        // Власна функціональність: перерахунок ціни з гривень у валюту країни за курсом з ResourceBundle
        BigDecimal rate = new BigDecimal(bundle.getString("rate"));
        DateTimeFormatter dateFormat = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM).withLocale(locale);

        Formatter f = new Formatter(new StringBuilder(), locale);
        f.format("[%s, %s]%n", locale.getDisplayLanguage(locale), currency.getCurrency().getCurrencyCode());
        f.format("%-25s %s%n", bundle.getString("purchase.date"), receipt.getPurchaseTime().format(dateFormat));
        f.format("%s%n", LINE);
        f.format("%-4s %-15s %-20s %19s%n", bundle.getString("column.number"), bundle.getString("column.product"),
                bundle.getString("column.category"), bundle.getString("column.price"));
        f.format("%s%n", LINE);
        int number = 1;
        for (Product p : receipt.getProducts()) {
            f.format("%-4s %-15s %-20s %19s%n", number++ + ".",
                    bundle.getString("product." + p.getCode()),
                    bundle.getString("category." + p.getCategoryCode()),
                    currency.format(convert(p.getPrice(), rate)));
        }
        f.format("%s%n", LINE);
        f.format("%-41s %19s%n", bundle.getString("total"), currency.format(convert(receipt.getTotal(), rate)));
        String result = f.toString();
        f.close();
        return result;
    }

    private static BigDecimal convert(BigDecimal priceUah, BigDecimal rate) {
        return priceUah.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
