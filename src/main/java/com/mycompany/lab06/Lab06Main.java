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
        ApartmentRepository repository = new ApartmentRepository();
        long id = repository.save(new Apartment("ул. Ленина, 1", 45.0, 1, 5_000_000));

        System.out.println("=== ПОИСК КВАРТИРЫ ===");
        try {
            System.out.println(repository.findById(id));
            repository.findById(999);
        } catch (ApartmentNotFoundException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Поиск завершён");
        }

        System.out.println("\n=== ПРОВЕРКА ПЛОЩАДИ ===");
        try {
            new Apartment("пр. Мира, 10", -5, 2, 8_500_000);
        } catch (InvalidApartmentDataException e) {
            log.error("Ошибка данных квартиры: {}", e.getMessage());
        }

        Path file = Path.of("target", "lab06-apartments.txt");
        try {
            Files.createDirectories(file.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                for (Apartment apartment : repository.findAll()) {
                    writer.write(apartment.toString());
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
