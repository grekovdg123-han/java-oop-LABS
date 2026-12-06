package com.mycompany.lab09;

public class Lab09Main {
    public static void main(String[] args) throws InterruptedException {
        final int operations = 1000;
        Warehouse warehouse = new Warehouse(100);
        Thread[] threads = new Thread[6];

        for (int i = 0; i < 3; i++) {
            threads[i] = new Thread(new Producer(warehouse, operations), "Производитель-" + (i + 1));
            threads[i + 3] = new Thread(new Consumer(warehouse, operations), "Потребитель-" + (i + 1));
        }

        long start = System.nanoTime();
        for (Thread thread : threads) thread.start();
        for (Thread thread : threads) thread.join();
        double milliseconds = (System.nanoTime() - start) / 1_000_000.0;

        System.out.println("=== ЛАБОРАТОРНАЯ №9: СКЛАД ===");
        System.out.println("Произведено: " + warehouse.getProduced());
        System.out.println("Потреблено: " + warehouse.getConsumed());
        System.out.println("Остаток: " + warehouse.getStock());
        System.out.println("Максимум на складе: " + warehouse.getMaxStock());
        System.out.printf("Время: %.2f мс%n", milliseconds);

        if (warehouse.getProduced() != 3000 || warehouse.getConsumed() != 3000
                || warehouse.getStock() != 0 || warehouse.getMaxStock() > warehouse.getCapacity()) {
            throw new IllegalStateException("Нарушена согласованность склада");
        }
    }
}
