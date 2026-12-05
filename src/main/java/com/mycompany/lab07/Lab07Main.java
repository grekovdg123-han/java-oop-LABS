package com.mycompany.lab07;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Lab07Main {
    public static void main(String[] args) throws IOException {
        Path input = Path.of("src", "main", "resources", "users.csv");
        Path output = Path.of("target", "users_clean.csv");
        Files.createDirectories(output.getParent());
        UserCsvService service = new UserCsvService();
        UserCsvService.Result result = service.read(input);
        service.writeMasked(output, result.getUsers());

        System.out.println("=== ЧТЕНИЕ CSV: ВАРИАНТ 5 ===");
        System.out.println("Всего строк: " + result.getTotal());
        System.out.println("Успешно: " + result.getUsers().size());
        System.out.println("Ошибок: " + result.getInvalid());
        System.out.println("Дубликатов: " + result.getDuplicates());
        System.out.println("Результат: " + output);

        // Для небольшого файла демонстрируем второй способ чтения.
        long lines = Files.readAllLines(input, StandardCharsets.UTF_8).stream().skip(1).count();
        System.out.println("Строк через Files.readAllLines() + Stream API: " + lines);
    }
}
