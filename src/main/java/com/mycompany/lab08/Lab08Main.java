package com.mycompany.lab08;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.mycompany.lab07.UserCsv;
import com.mycompany.lab07.UserCsvService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Lab08Main {
    public static void main(String[] args) throws IOException {
        Path csv = Path.of("src", "main", "resources", "users.csv");
        Path json = Path.of("target", "users.json");
        Path xml = Path.of("target", "users.xml");
        Files.createDirectories(json.getParent());

        // CSV -> объекты -> JSON: простой ETL-пайплайн.
        UserCsvService.Result parsed = new UserCsvService().read(csv);
        List<User> users = parsed.getUsers().stream().map(Lab08Main::toUser).toList();

        ObjectMapper jsonMapper = new ObjectMapper();
        jsonMapper.registerModule(new JavaTimeModule());
        jsonMapper.enable(SerializationFeature.INDENT_OUTPUT);
        jsonMapper.writeValue(json.toFile(), users);
        List<User> fromJson = jsonMapper.readValue(json.toFile(), new TypeReference<List<User>>() { });

        XmlMapper xmlMapper = new XmlMapper();
        xmlMapper.registerModule(new JavaTimeModule());
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);
        xmlMapper.writeValue(xml.toFile(), new UserList(users));
        UserList fromXml = xmlMapper.readValue(xml.toFile(), UserList.class);

        System.out.println("=== JSON И XML: ВАРИАНТ 5 ===");
        System.out.println("Прочитано из CSV: " + parsed.getUsers().size());
        System.out.println("Прочитано из JSON: " + fromJson.size());
        System.out.println("Прочитано из XML: " + fromXml.getUsers().size());
        System.out.println("JSON: " + json);
        System.out.println("XML: " + xml);
    }

    private static User toUser(UserCsv source) {
        return new User(source.id(), source.username(), source.email(), source.password(),
            source.role(), source.createdAt(), null);
    }
}
