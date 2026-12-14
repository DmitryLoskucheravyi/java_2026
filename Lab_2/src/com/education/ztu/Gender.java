package com.education.ztu;

/**
 * Стать людини.
 */
public enum Gender {
    MALE("чоловіча"),
    FEMALE("жіноча");

    private final String title;

    Gender(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
