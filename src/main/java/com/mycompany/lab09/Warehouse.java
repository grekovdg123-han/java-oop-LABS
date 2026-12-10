package com.mycompany.lab09;

import java.util.ArrayDeque;
import java.util.Queue;

// Вариант 5: склад квартир с ограниченной вместимостью.
public class Warehouse {
    private final int capacity;
    private final Queue<Apartment> stock = new ArrayDeque<>();
    private int produced;
    private int consumed;
    private int maxStock;
    private double producedArea;
    private double consumedArea;

    public Warehouse(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Вместимость должна быть больше нуля");
        this.capacity = capacity;
    }

    public synchronized void add(Apartment apartment) throws InterruptedException {
        if (apartment == null) throw new IllegalArgumentException("Квартира не может быть null");
        while (stock.size() == capacity) wait();
        stock.add(apartment);
        produced++;
        producedArea += apartment.area();
        maxStock = Math.max(maxStock, stock.size());
        notifyAll();
    }

    public synchronized Apartment remove() throws InterruptedException {
        while (stock.isEmpty()) wait();
        Apartment apartment = stock.remove();
        consumed++;
        consumedArea += apartment.area();
        notifyAll();
        return apartment;
    }

    public synchronized int getStock() { return stock.size(); }
    public synchronized int getProduced() { return produced; }
    public synchronized int getConsumed() { return consumed; }
    public synchronized int getMaxStock() { return maxStock; }
    public synchronized double getProducedArea() { return producedArea; }
    public synchronized double getConsumedArea() { return consumedArea; }
    public int getCapacity() { return capacity; }
}
