package com.mycompany.lab10;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Lab10Main {
    private static final int FILE_COUNT = 8;

    public static void main(String[] args) throws IOException, InterruptedException {
        List<Path> files = new ArrayList<>();
        for (int i = 1; i <= FILE_COUNT; i++)
            files.add(Path.of("src", "main", "resources", "lab10", "apartments" + i + ".csv"));

        long start = System.nanoTime();
        List<ApartmentRecord> sequential = new SequentialLoader().loadFiles(files);
        double sequentialMs = (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();
        List<ApartmentRecord> parallel = new ParallelLoader().loadFiles(files);
        double parallelMs = (System.nanoTime() - start) / 1_000_000.0;

        if (!sequential.equals(parallel))
            throw new IllegalStateException("Содержимое или порядок записей не совпадает");

        // При повторном id сохраняем первую запись в порядке файлов.
        Map<Long, ApartmentRecord> unique = new LinkedHashMap<>();
        for (ApartmentRecord a : parallel) unique.putIfAbsent(a.id(), a);
        List<ApartmentRecord> free = unique.values().stream()
            .filter(a -> a.status() == ApartmentStatus.FREE).toList();

        System.out.println("=== ЛАБОРАТОРНАЯ №10: ЗАГРУЗКА КВАРТИР ===");
        System.out.println("Файлов: " + files.size() + ", потоков в пуле: " + ParallelLoader.THREADS);
        System.out.println("Загружено последовательно: " + sequential.size());
        System.out.println("Загружено параллельно: " + parallel.size());
        System.out.println("Удалено повторов: " + (parallel.size() - unique.size()));
        System.out.println("Уникальных ID: " + unique.size());
        System.out.println("Свободных квартир: " + free.size());
        System.out.printf("Последовательно: %.2f мс%n", sequentialMs);
        System.out.printf("Параллельно: %.2f мс%n", parallelMs);
    }
}
