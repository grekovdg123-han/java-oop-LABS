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

public class UserLoader implements Callable<List<UserRecord>> {
    private static final Logger log = LoggerFactory.getLogger(UserLoader.class);
    private static final String HEADER = "id,username,email,password,role,createdAt,active";
    private final Path file;

    public UserLoader(Path file) { this.file = file; }

    @Override
    public List<UserRecord> call() throws IOException {
        List<UserRecord> users = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            if (!HEADER.equals(reader.readLine())) throw new IOException("Неверный заголовок: " + file);
            String line;
            int number = 1;
            while ((line = reader.readLine()) != null) {
                number++;
                if (Thread.currentThread().isInterrupted()) throw new IOException("Чтение прервано: " + file);
                try {
                    List<String> fields = CsvParser.parseLine(line);
                    if (fields.size() != 7) throw new IllegalArgumentException("Ожидалось 7 полей");
                    long id = Long.parseLong(fields.get(0));
                    String username = fields.get(1);
                    String email = fields.get(2);
                    String active = fields.get(6);
                    if (id <= 0 || username.isBlank() || !email.contains("@"))
                        throw new IllegalArgumentException("Некорректный пользователь");
                    if (!active.equals("true") && !active.equals("false"))
                        throw new IllegalArgumentException("active должен быть true или false");
                    users.add(new UserRecord(id, username, email, Boolean.parseBoolean(active)));
                } catch (IllegalArgumentException e) {
                    log.warn("Пропущена строка {} в {}: {}", number, file, e.getMessage());
                }
            }
        }
        log.info("{}: загружено {} пользователей", file.getFileName(), users.size());
        return users;
    }
}
