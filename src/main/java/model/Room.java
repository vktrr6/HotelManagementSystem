package model;

import java.math.BigDecimal;

public class Room {

    private int id;
    private int number;
    private RoomType type;
    private int capacity;
    private BigDecimal price;
    private int hotelId;

    public Room() {
    }

    public Room(int number, RoomType type, int capacity, BigDecimal price, int hotelId) {
        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.price = price;
        this.hotelId = hotelId;
    }

    //Getters
    public int getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public RoomType getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getHotelId() {
        return hotelId;
    }

    //Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setType(RoomType type) {
        this.type = type;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setHotelId(int hotelId) {
        this.hotelId = hotelId;
    }

    @Override
    public String toString() {
        return String.format("Room ID: %d | Number: %d | Type: %s | Capacity: %d | Price: %s | Hotel ID: %d", id, number, type, capacity, price, hotelId);
    }
}