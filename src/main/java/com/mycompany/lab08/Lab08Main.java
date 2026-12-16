package com.mycompany.lab08;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.mycompany.lab07.ApartmentCsv;
import com.mycompany.lab07.ApartmentCsvService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class Lab08Main {
    public static void main(String[] args) throws IOException {
        Path csv = Path.of("src", "main", "resources", "apartments.csv");
        Path json = Path.of("target", "apartments.json");
        Path xml = Path.of("target", "apartments.xml");
        Files.createDirectories(json.getParent());

        ApartmentCsvService.Result parsed = new ApartmentCsvService().read(csv);
        List<Apartment> apartments = parsed.getApartments().stream()
            .map(Lab08Main::toApartment).toList();

        ObjectMapper jsonMapper = new ObjectMapper();
        jsonMapper.registerModule(new JavaTimeModule());
        jsonMapper.enable(SerializationFeature.INDENT_OUTPUT);
        jsonMapper.writeValue(json.toFile(), apartments);
        List<Apartment> fromJson = jsonMapper.readValue(json.toFile(),
            new TypeReference<List<Apartment>>() { });

        XmlMapper xmlMapper = new XmlMapper();
        xmlMapper.registerModule(new JavaTimeModule());
        xmlMapper.enable(SerializationFeature.INDENT_OUTPUT);
        xmlMapper.writeValue(xml.toFile(), new ApartmentList(apartments));
        ApartmentList fromXml = xmlMapper.readValue(xml.toFile(), ApartmentList.class);

        if (fromJson.size() != apartments.size() || fromXml.getApartments().size() != apartments.size())
            throw new IllegalStateException("Число квартир после чтения не совпадает");
        if (fromJson.stream().anyMatch(a -> a.getInternalNote() != null)
                || fromXml.getApartments().stream().anyMatch(a -> a.getInternalNote() != null))
            throw new IllegalStateException("Служебное поле попало в выгрузку");
        System.out.println("=== JSON И XML: КВАРТИРЫ ===");
        System.out.println("Прочитано из CSV: " + apartments.size());
        System.out.println("Прочитано из JSON: " + fromJson.size());
        System.out.println("Прочитано из XML: " + fromXml.getApartments().size());
        System.out.println("Площадь > 50 м²: " + fromJson.stream()
            .filter(apartment -> apartment.getArea() > 50).count());
        System.out.println("Служебная заметка исключена из JSON и XML");
        System.out.println("Файлы: " + json + ", " + xml);
    }

    private static Apartment toApartment(ApartmentCsv source) {
        Apartment apartment = new Apartment(source.id(), source.address(), source.area(), source.rooms(),
            source.price(), LocalDate.now());
        apartment.setInternalNote("Для внутренней проверки");
        return apartment;
    }
}
