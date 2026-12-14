package com.education.ztu;

import com.education.ztu.game.Student;
import com.education.ztu.game.Team;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Завдання 2: серіалізація та десеріалізація сутностей пакету game.
 */
public class SerializationDemo {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Team<Student> team = new Team<>("Vpered");
        team.addNewParticipant(new Student("Mykola", 20));
        team.addNewParticipant(new Student("Viktoria", 21));
        team.addNewParticipant(new Student("Taras", 19));
        team.playWith(new Team<>("Suparnyky"));   // учасники отримують очки (transient-поле score)

        File file = new File("files/team.ser");
        file.getParentFile().mkdirs();
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(team);
        }
        System.out.println("\nДо серіалізації:      " + team);
        System.out.println("Записано у " + file.getPath() + " (" + file.length() + " байт)");

        Team<Student> restored;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            @SuppressWarnings("unchecked")
            Team<Student> read = (Team<Student>) in.readObject();
            restored = read;
        }
        System.out.println("Після десеріалізації: " + restored);
        System.out.println("Учасники рівні (equals не враховує score): "
                + team.getParticipants().equals(restored.getParticipants()));
        System.out.println("Той самий об'єкт: " + (team == restored));
        System.out.println("score після десеріалізації = 0, бо поле transient");
    }
}
