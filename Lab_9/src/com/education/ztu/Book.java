package com.education.ztu;

/**
 * Користувацький клас для дослідження через Reflection API.
 */
@Info(description = "Книга в бібліотеці", version = 2, tags = {"reflection", "lab9"})
public class Book {

    public String title;
    public String author;

    @Range(min = 1, max = 5000)
    private int pages;

    @Range(min = 1450, max = 2026)
    private int year;

    private boolean available = true;

    public Book() {
        this("Без назви", "Невідомий", 100, 2000);
    }

    public Book(String title, String author) {
        this(title, author, 100, 2000);
    }

    public Book(String title, String author, int pages, int year) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.year = year;
    }

    @Info(description = "Коротка інформація про книгу")
    public String describe() {
        return "«" + title + "», " + author + ", " + year + " р., " + pages + " с."
                + (available ? "" : " (видана)");
    }

    public boolean borrow(String reader) {
        if (!available) {
            return false;
        }
        available = false;
        System.out.println("Книгу «" + title + "» видано читачу " + reader);
        return true;
    }

    public int readingDays(int pagesPerDay) {
        return (int) Math.ceil((double) pages / pagesPerDay);
    }

    private String secret() {
        return "приватний метод викликано для «" + title + "»";
    }

    public int getPages() {
        return pages;
    }

    public int getYear() {
        return year;
    }
}
