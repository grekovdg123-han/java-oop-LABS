package com.mycompany.lab10;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Lab10Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        List<Path> files = new ArrayList<>();
        for (int i = 1; i <= 8; i++)
            files.add(Path.of("src", "main", "resources", "lab10", "apartments" + i + ".csv"));

        long start = System.nanoTime();
        List<ApartmentRecord> sequential = new SequentialLoader().loadFiles(files);
        double sequentialMs = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        List<ApartmentRecord> parallel = new ParallelLoader().loadFiles(files);
        double parallelMs = (System.nanoTime() - start) / 1_000_000.0;

        List<ApartmentRecord> spacious = parallel.stream()
            .filter(apartment -> apartment.area() > 50).toList();
        Set<Long> uniqueIds = new HashSet<>();
        for (ApartmentRecord apartment : parallel) uniqueIds.add(apartment.id());

        System.out.println("=== ЛАБОРАТОРНАЯ №10: ЗАГРУЗКА КВАРТИР ===");
        System.out.println("Файлов: " + files.size() + ", потоков в пуле: 4");
        System.out.println("Загружено последовательно: " + sequential.size());
        System.out.println("Загружено параллельно: " + parallel.size());
        System.out.println("Площадь > 50 м²: " + spacious.size());
        System.out.println("Уникальных ID: " + uniqueIds.size());
        System.out.printf("Последовательно: %.2f мс%n", sequentialMs);
        System.out.printf("Параллельно: %.2f мс%n", parallelMs);

        if (sequential.size() != parallel.size() || parallel.size() != 24_000
                || uniqueIds.size() != parallel.size() || spacious.size() != 12_000) {
            throw new IllegalStateException("Результаты загрузки не совпадают");
        }
    }
}
