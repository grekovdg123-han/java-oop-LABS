package com.mycompany.lab09;

public class WarehouseCheck {
    public static void main(String[] args) throws InterruptedException {
        for (int capacity : new int[] {1, 10, 100}) {
            for (int attempt = 0; attempt < 20; attempt++) {
                Warehouse warehouse = new Warehouse(capacity);
                Thread[] threads = new Thread[6];
                for (int i = 0; i < 3; i++) {
                    threads[i] = new Thread(new Producer(warehouse, i + 1, 100));
                    threads[i + 3] = new Thread(new Consumer(warehouse, 100));
                }
                for (Thread thread : threads) thread.start();
                for (Thread thread : threads) thread.join();
                if (warehouse.getProduced() != 300 || warehouse.getConsumed() != 300
                        || warehouse.getStock() != 0 || warehouse.getMaxStock() > capacity
                        || warehouse.getProducedArea() != warehouse.getConsumedArea()) {
                    throw new AssertionError("Ошибка при вместимости " + capacity);
                }
            }
        }
        System.out.println("Проверка склада квартир пройдена: 60 запусков");
    }
}
