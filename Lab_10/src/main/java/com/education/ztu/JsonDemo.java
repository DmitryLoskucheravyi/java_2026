package com.education.ztu;

import com.education.ztu.game.Participant;
import com.education.ztu.game.Student;
import com.education.ztu.game.Team;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Завдання 6: перетворення сутностей Java ↔ JSON за допомогою Jackson.
 */
public class JsonDemo {

    public static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

        Team<Student> team = new Team<>("Vpered");
        team.addNewParticipant(new Student("Mykola", 20));
        team.addNewParticipant(new Student("Viktoria", 21));

        System.out.println("Java -> JSON (рядок):");
        String json = mapper.writeValueAsString(team);
        System.out.println(json);

        File file = new File("files/team.json");
        mapper.writeValue(file, team);
        System.out.println("Записано у " + file.getPath());

        System.out.println("\nJSON -> Java (з файлу, TypeReference зберігає параметр типу Team<Student>):");
        Team<Student> restored = mapper.readValue(file, new TypeReference<Team<Student>>() {
        });
        System.out.println(restored);
        System.out.println("Клас першого учасника: " + restored.getParticipants().get(0).getClass().getSimpleName());

        System.out.println("\nJSON -> список учасників різних ліг (поле type визначає клас):");
        String mixed = """
                [{"type":"schoolar","name":"Olga","age":14},
                 {"type":"employee","name":"Oksana","age":25}]""";
        List<Participant> participants = mapper.readValue(mixed, new TypeReference<>() {
        });
        participants.forEach(System.out::println);
    }
}
