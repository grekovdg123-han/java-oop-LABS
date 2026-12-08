package com.mycompany.lab06;

public class Apartment {
    private long id;
    private String address;
    private double area;
    private int rooms;
    private double price;

    public Apartment(String address, double area, int rooms, double price) {
        setAddress(address);
        setArea(area);
        setRooms(rooms);
        setPrice(price);
    }

    public long getId() { return id; }
    void setId(long id) { this.id = id; }
    public String getAddress() { return address; }
    public double getArea() { return area; }
    public int getRooms() { return rooms; }
    public double getPrice() { return price; }

    public void setAddress(String address) {
        if (address == null || address.isBlank())
            throw new InvalidApartmentDataException("Адрес не может быть пустым");
        this.address = address;
    }

    public void setArea(double area) {
        if (!Double.isFinite(area) || area <= 0)
            throw new InvalidApartmentDataException("Площадь должна быть положительным числом");
        this.area = area;
    }

    public void setRooms(int rooms) {
        if (rooms < 1 || rooms > 10)
            throw new InvalidApartmentDataException("Количество комнат должно быть от 1 до 10");
        this.rooms = rooms;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0)
            throw new InvalidApartmentDataException("Цена должна быть положительным числом");
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("Квартира #%d: %s, %.1f м², %d комн., %.0f руб.",
            id, address, area, rooms, price);
    }
}
