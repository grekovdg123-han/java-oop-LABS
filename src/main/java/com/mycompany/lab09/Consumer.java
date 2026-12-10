package com.mycompany.lab09;

public class Consumer implements Runnable {
    private final Warehouse warehouse;
    private final int operations;

    public Consumer(Warehouse warehouse, int operations) {
        this.warehouse = warehouse;
        this.operations = operations;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < operations; i++) warehouse.remove();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
