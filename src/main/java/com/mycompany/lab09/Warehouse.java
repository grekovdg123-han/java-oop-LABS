package com.mycompany.lab09;

// Вариант 5: общий склад для производителей и потребителей.
public class Warehouse {
    private final int capacity;
    private int stock;
    private int produced;
    private int consumed;
    private int maxStock;

    public Warehouse(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Вместимость должна быть больше нуля");
        this.capacity = capacity;
    }

    public synchronized void add() throws InterruptedException {
        while (stock == capacity) wait();
        stock++;
        produced++;
        maxStock = Math.max(maxStock, stock);
        notifyAll();
    }

    public synchronized void remove() throws InterruptedException {
        while (stock == 0) wait();
        stock--;
        consumed++;
        notifyAll();
    }

    public synchronized int getStock() { return stock; }
    public synchronized int getProduced() { return produced; }
    public synchronized int getConsumed() { return consumed; }
    public synchronized int getMaxStock() { return maxStock; }
    public int getCapacity() { return capacity; }
}
