package com.mycompany.lab05;

import java.util.Arrays;

public class Lab05Main {
    public static <T> void swap(T[] array, int i, int j) {
        T value = array[i];
        array[i] = array[j];
        array[j] = value;
    }

    public static void main(String[] args) {
        Apartment first = new Apartment(1, "ул. Ленина, 1", 45.0, 1, 5_000_000);
        Apartment second = new Apartment(2, "пр. Мира, 10", 65.5, 2, 8_500_000);
        Apartment third = new Apartment(3, "ЖК Солнечный", 80.0, 3, 12_000_000);

        System.out.println("=== ОБОБЩЁННЫЕ ТИПЫ И МЕТОД ===");
        Pair<Double, Double> areas = new Pair<>(first.area(), second.area());
        System.out.println("Площади: " + areas.getFirst() + " и " + areas.getSecond());
        System.out.println("Минимум: " + Pair.min(areas.getFirst(), areas.getSecond()));
        System.out.println("Максимум: " + Pair.max(areas.getFirst(), areas.getSecond()));
        Apartment[] apartments = {first, second};
        swap(apartments, 0, 1);
        System.out.println("После обмена: " + Arrays.toString(apartments));

        Repository<Apartment> repository = new Repository<>();
        long id = repository.save(first);
        repository.save(second);
        System.out.println("\n=== РЕПОЗИТОРИЙ КВАРТИР ===");
        System.out.println("По id: " + repository.findById(id));
        System.out.println("Все: " + repository.findAll());
        System.out.println("Удалено: " + repository.delete(id));

        TreeMap<Double, Apartment> byArea = new TreeMap<>();
        byArea.put(first.area(), first);
        byArea.put(second.area(), second);
        byArea.put(third.area(), third);
        System.out.println("\n=== ДЕРЕВО ПО ПЛОЩАДИ ===");
        System.out.println("Площади по возрастанию: " + byArea.keys());
        System.out.println("Квартира 65.5 м²: " + byArea.get(65.5));
    }
}
