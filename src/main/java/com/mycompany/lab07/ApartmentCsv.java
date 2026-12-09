package com.mycompany.lab07;

public record ApartmentCsv(long id, String address, double area, int rooms, double price) {
    @Override
    public String toString() {
        return String.format("Квартира #%d: %s, %.1f м², %d комн., %.0f руб.",
            id, address, area, rooms, price);
    }
}
