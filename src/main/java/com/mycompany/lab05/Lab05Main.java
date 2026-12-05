package com.mycompany.lab05;

import java.util.Arrays;

public class Lab05Main {
    public static <T> void swap(T[] array, int i, int j) {
        T value = array[i];
        array[i] = array[j];
        array[j] = value;
    }

    public static void main(String[] args) {
        System.out.println("=== ОБОБЩЁННАЯ ПАРА И МЕТОД ===");
        Pair<Integer, String> pair = new Pair<>(8, "квартира");
        System.out.println(pair.getFirst() + ": " + pair.getSecond());
        System.out.println("min=" + Pair.min(3, 8) + ", max=" + Pair.max(3, 8));
        String[] addresses = {"ул. Ленина", "пр. Мира"};
        swap(addresses, 0, 1);
        System.out.println(Arrays.toString(addresses));

        System.out.println("\n=== РЕПОЗИТОРИЙ ===");
        Repository<String> repository = new Repository<>();
        long id = repository.save("Квартира на Ленина");
        System.out.println(repository.findById(id));
        System.out.println(repository.findAll());
        System.out.println("Удалено: " + repository.delete(id));

        System.out.println("\n=== ДЕРЕВО ПОИСКА: ВАРИАНТ 5 ===");
        TreeMap<Integer, String> tree = new TreeMap<>();
        tree.put(65, "пр. Мира, 10");
        tree.put(45, "ул. Ленина, 1");
        tree.put(80, "ЖК Солнечный");
        tree.put(65, "пр. Мира, 12"); // Обновление значения ключа
        System.out.println("Ключи по возрастанию: " + tree.keys());
        System.out.println("Площадь 65 м²: " + tree.get(65));
        System.out.println("Размер дерева: " + tree.size());
    }
}
