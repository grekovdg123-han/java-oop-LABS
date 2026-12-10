package com.mycompany.lab09;

public record Apartment(long id, String address, double area) {
    public Apartment {
        if (id <= 0 || address == null || address.isBlank()
                || !Double.isFinite(area) || area <= 0)
            throw new IllegalArgumentException("Некорректные данные квартиры");
    }
}
