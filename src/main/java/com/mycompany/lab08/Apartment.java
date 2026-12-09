package com.mycompany.lab08;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Apartment {
    @JsonProperty("id")
    private long id;
    @JsonProperty("address")
    private String address;
    @JsonProperty("area")
    private double area;
    @JsonProperty("rooms")
    private int rooms;
    @JsonProperty("price")
    private double price;
    @JsonProperty("listedDate")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate listedDate;
    @JsonIgnore
    private String internalNote;

    public Apartment() { }

    public Apartment(long id, String address, double area, int rooms, double price,
                     LocalDate listedDate) {
        this.id = id;
        this.address = address;
        this.area = area;
        this.rooms = rooms;
        this.price = price;
        this.listedDate = listedDate;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }
    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public LocalDate getListedDate() { return listedDate; }
    public void setListedDate(LocalDate listedDate) { this.listedDate = listedDate; }
    public String getInternalNote() { return internalNote; }
    public void setInternalNote(String internalNote) { this.internalNote = internalNote; }

    @Override
    public String toString() {
        return String.format("Квартира #%d: %s, %.1f м², %d комн., %.0f руб.",
            id, address, area, rooms, price);
    }
}
