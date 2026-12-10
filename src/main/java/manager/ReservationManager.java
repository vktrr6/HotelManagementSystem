package manager;

import model.Hotel;
import model.Reservation;
import model.Room;
import storage.ReservationStorage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationManager {

    private final ReservationStorage reservationStorage;
    private final List<Reservation> reservations;
    private final RoomManager roomManager;

    public ReservationManager(RoomManager roomManager) {
        this.reservationStorage = new ReservationStorage();
        this.reservations = reservationStorage.getReservations();
        this.roomManager = roomManager;
    }

    public boolean hasReservationsForRoom(int roomId) {

        for (Reservation reservation : reservations) {

            if (reservation.getRoomId() == roomId) {
                return true;
            }
        }

        return false;
    }

    public boolean hasReservationsForHotel(int hotelId) {

        List<Room> rooms = roomManager.searchByHotel(hotelId);

        for  (Room room : rooms) {

            for (Reservation reservation : reservations) {

                if (reservation.getRoomId() == room.getId()) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean isRoomAvailable(int roomId, LocalDate checkInDate, LocalDate checkOutDate, int ignoredReservationId) {

        for (Reservation reservation : reservations) {

            if (reservation.getRoomId() == roomId
                    && reservation.getId() != ignoredReservationId) {

                if (checkInDate.isBefore(reservation.getCheckOut())
                        && checkOutDate.isAfter(reservation.getCheckIn())) {
                    return false;
                }
            }
        }

        return true;
    }

    public void addReservation(String clientName, int roomId, LocalDate checkInDate, LocalDate checkOutDate, int guestNumber) {

        Room room = roomManager.search(roomId);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (clientName == null || clientName.isBlank()) {
            System.out.println("Client name cannot be empty.");
            return;
        }

        if (guestNumber < 1 || guestNumber > room.getCapacity()) {
            System.out.println("Invalid number of guests.");
            return;
        }

        if (checkInDate == null || checkOutDate == null
                || !checkOutDate.isAfter(checkInDate)) {
            System.out.println("Invalid reservation dates.");
            return;
        }

        if (!isRoomAvailable(roomId, checkInDate, checkOutDate, -1)) {
            System.out.println("Room is not available for this period.");
            return;
        }

        int newId = 1;

        for (Reservation reservation : reservations) {
            if (reservation.getId() >= newId) {
                newId = reservation.getId() + 1;
            }
        }

        Reservation reservation = new Reservation(clientName, roomId, checkInDate, checkOutDate, guestNumber);

        reservation.setId(newId);

        reservations.add(reservation);
        reservationStorage.save(reservations);
        System.out.println("Reservation created successfully.");
    }

    public Reservation search(int id) {

        for (Reservation reservation : reservations) {
            if (reservation.getId() == id) {
                return reservation;
            }
        }

        return null;
    }

    public void print(int id) {

        Reservation reservation = search(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        System.out.println(reservation);
    }

    public void printAll() {

        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }

    public List<Reservation> searchByClientName(String clientName) {

        List<Reservation> results = new ArrayList<>();

        for (Reservation reservation : reservations) {
            if (reservation.getClientName().equalsIgnoreCase(clientName)) {
                results.add(reservation);
            }
        }

        return results;
    }

    public void editClientName(int id, String clientName) {

        Reservation reservation = search(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        if (clientName == null || clientName.isBlank()) {
            System.out.println("Client name cannot be empty.");
            return;
        }

        reservation.setClientName(clientName);
        reservationStorage.save(reservations);
    }

    public void editRoom(int id, int newId) {

        Reservation reservation = search(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        Room newRoom = roomManager.search(newId);

        if (newRoom == null) {
            System.out.println("Room not found.");
            return;
        }

        if (reservation.getGuestNumber() > newRoom.getCapacity()) {
            System.out.println("Not enough room capacity.");
            return;
        }

        if (!isRoomAvailable(newId, reservation.getCheckIn(), reservation.getCheckOut(), reservation.getId())) {

            System.out.println("Room is not available for this period.");
            return;
        }

        reservation.setRoomId(newId);
        reservationStorage.save(reservations);
    }

    public void editCheckInDate(int id, LocalDate checkInDate) {

        Reservation reservation = search(id);

        if (reservation == null) {

            System.out.println("Reservation not found.");
            return;
        }

        if (checkInDate == null || !reservation.getCheckOut().isAfter(checkInDate)) {

            System.out.println("Invalid check-in date.");
            return;
        }

        if (!isRoomAvailable(reservation.getRoomId(), checkInDate, reservation.getCheckOut(), reservation.getId())) {

            System.out.println("Room is not available for this period.");
            return;
        }

        reservation.setCheckIn(checkInDate);
        reservationStorage.save(reservations);
    }

    public void editCheckOutDate(int id, LocalDate checkOutDate) {

        Reservation reservation = search(id);

        if (reservation == null) {

            System.out.println("Reservation not found.");
            return;
        }

        if (checkOutDate == null || !reservation.getCheckIn().isBefore(checkOutDate)) {

            System.out.println("Invalid check-out date.");
            return;
        }

        if (!isRoomAvailable(reservation.getRoomId(), reservation.getCheckIn(), checkOutDate, reservation.getId())) {

            System.out.println("Room is not available for this period.");
            return;
        }

        reservation.setCheckOut(checkOutDate);
        reservationStorage.save(reservations);
    }

    public void editGuestNumber(int id, int guestNumber) {

        Reservation reservation = search(id);

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        Room room = roomManager.search(reservation.getRoomId());

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (guestNumber < 1 || guestNumber > room.getCapacity()) {
            System.out.println("Invalid number of guests.");
            return;
        }

        reservation.setGuestNumber(guestNumber);
        reservationStorage.save(reservations);
    }

    public void remove(int id) {

        Reservation reservation = search(id);

        if (reservation == null) {

            System.out.println("Reservation not found.");
            return;
        }

        reservations.remove(reservation);
        reservationStorage.save(reservations);

        System.out.println("Reservation removed successfully.");
    }
}