package com.mycompany.lab07;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Lab07Main {
    public static void main(String[] args) throws IOException {
        Path input = Path.of("src", "main", "resources", "apartments.csv");
        Path output = Path.of("target", "apartments_clean.csv");
        Files.createDirectories(output.getParent());
        ApartmentCsvService service = new ApartmentCsvService();
        ApartmentCsvService.Result result = service.read(input);
        service.writeClean(output, result.getApartments());

        System.out.println("=== ЧТЕНИЕ КВАРТИР ИЗ CSV ===");
        System.out.println("Всего строк: " + result.getTotal());
        System.out.println("Успешно: " + result.getApartments().size());
        System.out.println("Ошибок: " + result.getInvalid());
        System.out.println("Дубликатов id: " + result.getDuplicates());
        System.out.println("Площадь > 50 м²: " + result.getApartments().stream()
            .filter(apartment -> apartment.area() > 50).count());
        System.out.println("Результат: " + output);

        long lines = Files.readAllLines(input, StandardCharsets.UTF_8).stream().skip(1).count();
        System.out.println("Строк через Files.readAllLines() + Stream API: " + lines);
    }
}
