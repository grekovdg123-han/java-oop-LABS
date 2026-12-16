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

        repository.save(new Apartment("пр. Мира, 10", 65.5, 2, 8_500_000));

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
            writeApartments(file, repository);
            readApartments(file);
        } catch (IOException e) {
            log.error("Ошибка работы с файлом {}", file, e);
        }
        repository.delete(id);
    }

    private static void writeApartments(Path file, ApartmentRepository repository) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            for (Apartment a : repository.findAll()) {
                // Адрес идёт последним, поэтому в нём допустима точка с запятой.
                writer.write(a.getId() + ";" + a.getArea() + ";" + a.getRooms() + ";"
                    + a.getPrice() + ";" + a.getAddress());
                writer.newLine();
            }
        }
    }

    static void readApartments(Path file) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            int number = 0;
            while ((line = reader.readLine()) != null) {
                number++;
                try {
                    String[] fields = line.split(";", 5);
                    if (fields.length != 5) throw new InvalidApartmentDataException("Ожидалось 5 полей");
                    long id = Long.parseLong(fields[0]);
                    if (id <= 0) throw new InvalidApartmentDataException("Неверный id");
                    Apartment apartment = new Apartment(fields[4], Double.parseDouble(fields[1]),
                        Integer.parseInt(fields[2]), Double.parseDouble(fields[3]));
                    apartment.setId(id);
                    System.out.println("Из файла: " + apartment);
                } catch (NumberFormatException | InvalidApartmentDataException e) {
                    log.error("Строка {} пропущена: {}", number, e.getMessage());
                }
            }
        }
    }
}
