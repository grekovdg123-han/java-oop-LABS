package com.mycompany.lab05;

public record Apartment(long id, String address, double area, int rooms, double price) {
    public Apartment {
        if (id <= 0) throw new IllegalArgumentException("id должен быть больше нуля");
        if (address == null || address.isBlank()) throw new IllegalArgumentException("Адрес не может быть пустым");
        if (!Double.isFinite(area) || area <= 0) throw new IllegalArgumentException("Площадь должна быть больше нуля");
        if (rooms < 1 || rooms > 10) throw new IllegalArgumentException("Комнат должно быть от 1 до 10");
        if (!Double.isFinite(price) || price <= 0) throw new IllegalArgumentException("Цена должна быть больше нуля");
    }
}
