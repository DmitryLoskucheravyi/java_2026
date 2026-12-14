package com.education.ztu;

/**
 * Програма 7: масив символів латинського алфавіту та їх числові коди.
 */
public class Task7 {

    public static void main(String[] args) {
        char[] alphabet = new char['Z' - 'A' + 1];
        for (int i = 0; i < alphabet.length; i++) {
            alphabet[i] = (char) ('A' + i);
        }

        for (char letter : alphabet) {
            System.out.println(letter + " ==> " + (int) letter);
        }
    }
}
