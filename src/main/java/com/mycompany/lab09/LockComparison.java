package com.mycompany.lab09;

import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.IntConsumer;

/** Сравниваем три способа менять общий счёт на ремонт квартиры. */
public class LockComparison {
    private static final int CLIENTS = 10;
    private static final int OPERATIONS = 1000;
    private static final int MAX_AMOUNT = 100;
    // Начального остатка хватит даже при одних списаниях.
    private static final int INITIAL = CLIENTS * OPERATIONS * MAX_AMOUNT;
    private final ReentrantLock lock = new ReentrantLock();
    private int balance;

    private void change(int amount) {
        if (balance + amount >= 0) balance += amount;
    }

    private synchronized void changeSync(int amount) {
        change(amount);
    }

    private void changeLocked(int amount) {
        lock.lock();
        try {
            change(amount);
        } finally {
            lock.unlock();
        }
    }

    private void run(String name, int[][] payments, IntConsumer operation) throws InterruptedException {
        balance = INITIAL;
        Thread[] threads = new Thread[CLIENTS];
        for (int i = 0; i < CLIENTS; i++) {
            int[] amounts = payments[i];
            threads[i] = new Thread(() -> {
                for (int amount : amounts) operation.accept(amount);
            });
        }
        long start = System.nanoTime();
        for (Thread thread : threads) thread.start();
        for (Thread thread : threads) thread.join();
        System.out.printf("%s: %d руб., %.2f мс%n", name, balance, (System.nanoTime() - start) / 1_000_000.0);
    }

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random(42);
        int[][] payments = new int[CLIENTS][OPERATIONS];
        int expected = INITIAL;
        for (int[] row : payments) {
            for (int i = 0; i < row.length; i++) {
                int amount = random.nextInt(MAX_AMOUNT) + 1;
                row[i] = random.nextBoolean() ? amount : -amount;
                expected += row[i];
            }
        }
        System.out.println("Ожидаемый баланс: " + expected);
        LockComparison account = new LockComparison();
        account.run("Без защиты", payments, account::change);
        account.run("synchronized", payments, account::changeSync);
        account.run("ReentrantLock", payments, account::changeLocked);
    }
}
