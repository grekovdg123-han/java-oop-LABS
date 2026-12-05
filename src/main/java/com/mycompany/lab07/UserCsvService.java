package com.mycompany.lab07;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UserCsvService {
    public static class Result {
        private final List<UserCsv> users = new ArrayList<>();
        private int total;
        private int invalid;
        private int duplicates;

        public List<UserCsv> getUsers() { return users; }
        public int getTotal() { return total; }
        public int getInvalid() { return invalid; }
        public int getDuplicates() { return duplicates; }
    }

    public Result read(Path file) throws IOException {
        Result result = new Result();
        Set<Long> ids = new HashSet<>();
        Set<String> emails = new HashSet<>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            if (!"id,username,email,password,role,createdAt".equals(header))
                throw new IOException("Неверный заголовок CSV");
            String line;
            while ((line = reader.readLine()) != null) {
                result.total++;
                try {
                    UserCsv user = parseUser(line);
                    if (ids.contains(user.id()) || emails.contains(user.email())) {
                        result.duplicates++;
                        continue;
                    }
                    ids.add(user.id());
                    emails.add(user.email());
                    result.users.add(user);
                } catch (IllegalArgumentException e) {
                    result.invalid++;
                    System.out.println("Пропущена строка " + result.total + ": " + e.getMessage());
                }
            }
        }
        return result;
    }

    private UserCsv parseUser(String line) {
        List<String> fields = CsvParser.parseLine(line);
        if (fields.size() != 6) throw new IllegalArgumentException("Ожидалось 6 полей");
        long id = Long.parseLong(fields.get(0));
        if (id <= 0) throw new IllegalArgumentException("id должен быть > 0");
        String username = fields.get(1);
        String email = fields.get(2);
        String password = fields.get(3);
        String role = fields.get(4);
        if (username.isBlank()) throw new IllegalArgumentException("Пустой username");
        if (!email.contains("@")) throw new IllegalArgumentException("email должен содержать @");
        if (password.length() < 8) throw new IllegalArgumentException("Короткий password");
        if (role.isBlank()) throw new IllegalArgumentException("Пустая роль");
        return new UserCsv(id, username, email, password, role, LocalDate.parse(fields.get(5)));
    }

    public void writeMasked(Path file, List<UserCsv> users) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write("id,username,email,password,role,createdAt");
            writer.newLine();
            for (UserCsv user : users) {
                writer.write(user.id() + "," + CsvParser.escape(user.username()) + ","
                    + CsvParser.escape(user.email()) + ",********," + CsvParser.escape(user.role())
                    + "," + user.createdAt());
                writer.newLine();
            }
        }
    }
}
