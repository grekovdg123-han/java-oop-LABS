package com.mycompany.lab09;

public class Lab09Main {
    public static void main(String[] args) throws InterruptedException {
        final int pairs = 3;
        final int operations = 1000;
        final int expected = pairs * operations;
        Warehouse warehouse = new Warehouse(100);
        Thread[] threads = new Thread[2 * pairs];
        for (int i = 0; i < pairs; i++) {
            threads[i] = new Thread(new Producer(warehouse, i + 1, operations),
                "Производитель-" + (i + 1));
            threads[i + pairs] = new Thread(new Consumer(warehouse, operations),
                "Потребитель-" + (i + 1));
        }

        long start = System.nanoTime();
        for (Thread thread : threads) thread.start();
        for (Thread thread : threads) thread.join();
        double milliseconds = (System.nanoTime() - start) / 1_000_000.0;

        System.out.println("=== ЛАБОРАТОРНАЯ №9: СКЛАД КВАРТИР ===");
        System.out.println("Добавлено квартир: " + warehouse.getProduced());
        System.out.println("Удалено квартир: " + warehouse.getConsumed());
        System.out.println("Остаток: " + warehouse.getStock());
        System.out.println("Суммарная площадь: " + warehouse.getProducedArea() + " м²");
        System.out.println("Максимум на складе: " + warehouse.getMaxStock());
        System.out.printf("Время: %.2f мс%n", milliseconds);

        if (warehouse.getProduced() != expected || warehouse.getConsumed() != expected
                || warehouse.getStock() != 0 || warehouse.getMaxStock() > warehouse.getCapacity()
                || warehouse.getProducedArea() != warehouse.getConsumedArea()) {
            throw new IllegalStateException("Нарушена согласованность склада квартир");
        }
    }
}
