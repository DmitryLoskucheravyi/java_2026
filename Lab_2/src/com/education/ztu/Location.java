package com.education.ztu;

/**
 * Місто проживання людини.
 */
public enum Location {
    KIEV("Київ"),
    ZHYTOMYR("Житомир"),
    VINNYTSYA("Вінниця"),
    RIVNE("Рівне");

    private final String title;

    Location(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
