package manager;

import model.Hotel;
import model.Room;
import model.RoomType;
import storage.RoomStorage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class RoomManager {

    private final RoomStorage roomStorage;
    private final List<Room> rooms;
    private final HotelManager hotelManager;

    public RoomManager(HotelManager hotelManager) {
        this.roomStorage = new RoomStorage();
        this.rooms = roomStorage.getRooms();
        this.hotelManager = hotelManager;
    }

    public void add(int number, RoomType type, int capacity, BigDecimal price, int hotelId) {

        Hotel hotel = hotelManager.search(hotelId);

        if (hotel != null) {

            for (Room room : rooms) {
                if (room.getHotelId() == hotelId && room.getNumber() == number) {
                    System.out.println("This room number already exists in this hotel.");
                    return;
                }
            }

            int newId = 1;

            for (Room room : rooms) {
                if (room.getId() >= newId) {
                    newId = room.getId() + 1;
                }
            }

            Room room = new Room(number, type, capacity, price, hotelId);
            room.setId(newId);

            rooms.add(room);
            roomStorage.save(rooms);

        } else {
            System.out.println("Hotel not found.");
        }
    }

    public Room search(int id) {

        for (Room room : rooms) {
            if (room.getId() == id) {
                return room;
            }
        }

        return null;
    }

    public void printAll() {

        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    public void print(int id) {

        Room room = search(id);

        if (room != null) {
            System.out.println(room);
        }
        else {
            System.out.println("Room not found.");
        }
    }

    public List<Room> searchByType(RoomType type) {

        List<Room> tempRooms = new ArrayList<>();

        for (Room room : rooms) {
            if (room.getType() == type) {
                tempRooms.add(room);
            }
        }

        return tempRooms;
    }

    public List<Room> searchByCapacity(int capacity) {

        List<Room> tempRooms = new ArrayList<>();

        for (Room room : rooms) {
            if (room.getCapacity() == capacity) {
                tempRooms.add(room);
            }
        }

        return tempRooms;
    }

    public List<Room> searchByHotel(int hotelId) {

        List<Room> tempRooms = new ArrayList<>();

        for (Room room : rooms) {
            if (room.getHotelId() == hotelId) {
                tempRooms.add(room);
            }
        }

        return tempRooms;
    }

    public void editNumber(int id, int number) {

        Room room = search(id);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        for (Room existingRoom : rooms) {

            if (existingRoom.getHotelId() == room.getHotelId()
                    && existingRoom.getNumber() == number
                    && existingRoom.getId() != id) {

                System.out.println("This room number already exists in this hotel.");
                return;
            }
        }

        room.setNumber(number);
        roomStorage.save(rooms);
    }

    public void editType(int id, RoomType type) {

        Room room = search(id);

        if (room != null) {
            room.setType(type);
            roomStorage.save(rooms);
        } else {
            System.out.println("Room not found.");
        }
    }

    public void editCapacity(int id, int capacity) {

        if (capacity < 1) {
            System.out.println("Capacity must be at least 1.");
            return;
        }

        Room room = search(id);

        if (room != null) {
            room.setCapacity(capacity);
            roomStorage.save(rooms);
        } else {
            System.out.println("Room not found.");
        }
    }

    public void editPrice(int id, BigDecimal price) {

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Price cannot be negative.");
            return;
        }

        Room room = search(id);

        if (room != null) {
            room.setPrice(price);
            roomStorage.save(rooms);
        } else {
            System.out.println("Room not found.");
        }
    }

    public void remove(int id, ReservationManager reservationManager) {

        Room room = search(id);

        if (room != null && !reservationManager.hasReservationsForRoom(id)) {

            rooms.remove(room);
            roomStorage.save(rooms);

            System.out.println("Room removed successfully.");
        }

        else {
            System.out.println("Room cannot be removed or isn't found.");
        }
    }

    public void removeAllByHotel(int hotelId) {

        rooms.removeIf(room -> room.getHotelId() == hotelId);
        roomStorage.save(rooms);
    }
}