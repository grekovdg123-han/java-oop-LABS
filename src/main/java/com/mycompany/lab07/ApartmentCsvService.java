package com.mycompany.lab07;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ApartmentCsvService {
    public static final String HEADER = "id,address,area,rooms,price";

    public static class Result {
        private final List<ApartmentCsv> apartments = new ArrayList<>();
        private int total;
        private int invalid;
        private int duplicates;

        public List<ApartmentCsv> getApartments() { return apartments; }
        public int getTotal() { return total; }
        public int getInvalid() { return invalid; }
        public int getDuplicates() { return duplicates; }
    }

    public Result read(Path file) throws IOException {
        Result result = new Result();
        Set<Long> ids = new HashSet<>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            if (!HEADER.equals(reader.readLine())) throw new IOException("Неверный заголовок CSV");
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line, result, ids);
            }
        }
        return result;
    }

    /** Второй способ читает весь файл в память и сохраняет порядок строк. */
    public Result readWithStream(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        if (lines.isEmpty() || !HEADER.equals(lines.get(0))) throw new IOException("Неверный заголовок CSV");
        Result result = new Result();
        Set<Long> ids = new HashSet<>();
        lines.stream().skip(1).forEachOrdered(line -> processLine(line, result, ids));
        return result;
    }

    private void processLine(String line, Result result, Set<Long> ids) {
        result.total++;
        try {
            ApartmentCsv apartment = parseApartment(line);
            if (ids.add(apartment.id())) {
                result.apartments.add(apartment);
            } else {
                result.duplicates++;
            }
        } catch (IllegalArgumentException e) {
            result.invalid++;
            System.out.println("Пропущена строка " + result.total + ": " + e.getMessage());
        }
    }

    private ApartmentCsv parseApartment(String line) {
        List<String> fields = CsvParser.parseLine(line);
        if (fields.size() != 5) throw new IllegalArgumentException("Ожидалось 5 полей");
        long id = Long.parseLong(fields.get(0));
        String address = fields.get(1);
        double area = Double.parseDouble(fields.get(2));
        int rooms = Integer.parseInt(fields.get(3));
        double price = Double.parseDouble(fields.get(4));
        if (id <= 0 || address.isBlank() || !Double.isFinite(area) || area <= 0
                || rooms < 1 || rooms > 10 || !Double.isFinite(price) || price <= 0)
            throw new IllegalArgumentException("Некорректные данные квартиры");
        return new ApartmentCsv(id, address, area, rooms, price);
    }

    public void writeClean(Path file, List<ApartmentCsv> apartments) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write(HEADER);
            writer.newLine();
            for (ApartmentCsv apartment : apartments) {
                writer.write(apartment.id() + "," + CsvParser.escape(apartment.address()) + ","
                    + apartment.area() + "," + apartment.rooms() + "," + apartment.price());
                writer.newLine();
            }
        }
    }
}
