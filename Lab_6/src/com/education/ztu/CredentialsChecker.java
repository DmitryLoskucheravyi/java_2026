package com.education.ztu;

/**
 * Завдання 2: перевірка логіну та паролю з власними винятками.
 */
public class CredentialsChecker {

    private static final String ALLOWED = "[A-Za-z0-9_]+";
    private static final int MAX_LENGTH = 20;

    public static boolean checkCredentials(String login, String password, String confirmPassword) {
        try {
            if (login == null || !login.matches(ALLOWED) || login.length() >= MAX_LENGTH) {
                throw new WrongLoginException("Логін має містити лише латинські літери, цифри, '_' "
                        + "і бути коротшим за " + MAX_LENGTH + " символів");
            }
            if (password == null || !password.matches(ALLOWED) || password.length() >= MAX_LENGTH) {
                throw new WrongPasswordException("Пароль має містити лише латинські літери, цифри, '_' "
                        + "і бути коротшим за " + MAX_LENGTH + " символів");
            }
            if (!password.equals(confirmPassword)) {
                throw new WrongPasswordException("Пароль і підтвердження не збігаються");
            }
            return true;
        } catch (WrongLoginException | WrongPasswordException e) {
            System.out.println("  " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
        String[][] cases = {
                {"student_2024", "Java_17", "Java_17"},
                {"студент", "Java_17", "Java_17"},
                {"very_long_login_12345", "Java_17", "Java_17"},
                {"user one", "Java_17", "Java_17"},
                {"user_1", "pass word", "pass word"},
                {"user_1", "Java_17", "Java_18"},
                {null, "Java_17", "Java_17"},
        };
        for (String[] c : cases) {
            System.out.printf("checkCredentials(%s, %s, %s):%n", c[0], c[1], c[2]);
            System.out.println("  результат: " + checkCredentials(c[0], c[1], c[2]));
        }
    }
}
