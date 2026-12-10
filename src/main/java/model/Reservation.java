package model;

import java.time.LocalDate;

public class Reservation {

    private int id;
    private String clientName;
    private int roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int guestNumber;

    public Reservation() {}

    public Reservation(String clientName, int roomId, LocalDate checkIn, LocalDate checkOut, int guestNumber) {
        this.clientName = clientName;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.guestNumber = guestNumber;
    }

    //Getters
    public int getId() {
        return id;
    }

    public String getClientName() {
        return clientName;
    }

    public int getRoomId() {
        return roomId;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public int getGuestNumber() {
        return guestNumber;
    }

    //Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public void setGuestNumber(int guestNumber) {
        this.guestNumber = guestNumber;
    }

    @Override
    public String toString() {
        return String.format(
                "Reservation ID: %d | Client: %s | Room ID: %d | Check-in: %s | Check-out: %s | Guests: %d", id, clientName, roomId, checkIn, checkOut, guestNumber);
    }
}