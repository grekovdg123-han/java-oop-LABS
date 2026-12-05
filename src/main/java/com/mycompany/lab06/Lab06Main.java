package com.mycompany.lab06;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Lab06Main {
    private static final Logger log = LoggerFactory.getLogger(Lab06Main.class);

    public static void main(String[] args) {
        UserRepository repository = new UserRepository();
        System.out.println("=== СОХРАНЕНИЕ ПОЛЬЗОВАТЕЛЯ ===");
        long id = repository.save(new User("ivan", "ivan@example.com", "REDACTED", "USER"));

        System.out.println("\n=== CHECKED-ИСКЛЮЧЕНИЕ ===");
        try {
            System.out.println(repository.findById(id));
            repository.findById(999);
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Поиск завершён");
        }

        System.out.println("\n=== ВАЛИДАЦИЯ ===");
        try {
            new User("", "bad", "X", "USER");
        } catch (InvalidUserDataException e) {
            log.error("Ошибка валидации: {}", e.getMessage());
        }

        // Ресурс закрывается автоматически и при ошибке чтения/записи.
        Path file = Path.of("target", "lab06-users.txt");
        try {
            Files.createDirectories(file.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                for (User user : repository.findAll()) {
                    writer.write(user.toString());
                    writer.newLine();
                }
            }
            try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                System.out.println("Из файла: " + reader.readLine());
            }
        } catch (IOException e) {
            log.error("Ошибка работы с файлом {}", file, e);
        }
        repository.delete(id);
    }
}
