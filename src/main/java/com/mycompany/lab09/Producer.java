package com.mycompany.lab09;

public class Producer implements Runnable {
    private final Warehouse warehouse;
    private final int producerNumber;
    private final int operations;

    public Producer(Warehouse warehouse, int producerNumber, int operations) {
        this.warehouse = warehouse;
        this.producerNumber = producerNumber;
        this.operations = operations;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= operations; i++) {
                long id = (long) (producerNumber - 1) * operations + i;
                double area = i % 2 == 0 ? 60.0 : 40.0;
                warehouse.add(new Apartment(id, "Дом " + producerNumber + ", квартира " + i, area));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
