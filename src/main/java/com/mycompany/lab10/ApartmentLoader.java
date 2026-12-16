package com.mycompany.lab10;

import com.mycompany.lab07.CsvParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApartmentLoader implements Callable<List<ApartmentRecord>> {
    private static final Logger log = LoggerFactory.getLogger(ApartmentLoader.class);
    private static final String HEADER = "id,address,area,rooms,price,status";
    private final Path file;

    public ApartmentLoader(Path file) { this.file = file; }

    @Override
    public List<ApartmentRecord> call() throws IOException {
        List<ApartmentRecord> apartments = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            if (!HEADER.equals(reader.readLine())) throw new IOException("Неверный заголовок: " + file);
            String line;
            int number = 1;
            while ((line = reader.readLine()) != null) {
                number++;
                if (Thread.currentThread().isInterrupted()) throw new IOException("Чтение прервано: " + file);
                try {
                    List<String> fields = CsvParser.parseLine(line);
                    if (fields.size() != 6) throw new IllegalArgumentException("Ожидалось 6 полей");
                    long id = Long.parseLong(fields.get(0));
                    String address = fields.get(1);
                    double area = Double.parseDouble(fields.get(2));
                    int rooms = Integer.parseInt(fields.get(3));
                    double price = Double.parseDouble(fields.get(4));
                    ApartmentStatus status = ApartmentStatus.valueOf(fields.get(5));
                    if (id <= 0 || address.isBlank() || !Double.isFinite(area) || area <= 0
                            || rooms < 1 || rooms > 10 || !Double.isFinite(price) || price <= 0)
                        throw new IllegalArgumentException("Некорректная квартира");
                    apartments.add(new ApartmentRecord(id, address, area, rooms, price, status));
                } catch (IllegalArgumentException e) {
                    log.warn("Пропущена строка {} в {}: {}", number, file, e.getMessage());
                }
            }
        }
        log.info("{}: загружено {} квартир", file.getFileName(), apartments.size());
        return apartments;
    }
}
