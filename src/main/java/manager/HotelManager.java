package manager;

import model.Hotel;
import model.Room;
import storage.HotelStorage;

import java.util.ArrayList;
import java.util.List;

public class HotelManager {

    private final HotelStorage hotelStorage;
    private final List<Hotel> hotels;

    public HotelManager() {
        this.hotelStorage = new HotelStorage();
        this.hotels = hotelStorage.load();
    }

    public void add(String name, String city) {

        int newId = 1;

        for (Hotel hotel : hotels) {
            if (hotel.getId() >= newId) {
                newId = hotel.getId() + 1;
            }
        }

        Hotel hotel = new Hotel(name, city);
        hotel.setId(newId);

        hotels.add(hotel);

        hotelStorage.save(hotels);
    }

    public Hotel search(int id) {

        for (Hotel hotel : hotels) {
            if (hotel.getId() == id) {
                return hotel;
            }
        }

        return null;
    }

    public void printAll() {

        for (Hotel hotel : hotels) {
            System.out.println(hotel);
        }
    }

    public void print(int id) {

        Hotel hotel = search(id);

        if (hotel != null) {
            System.out.println(hotel);
        }
        else {
            System.out.println("Hotel not found.");
        }
    }

    public List<Hotel> searchByName(String name) {

        List<Hotel> tempHotels = new ArrayList<>();

        for (Hotel hotel : hotels) {
            if (hotel.getName().toLowerCase().contains(name.toLowerCase())) {
                tempHotels.add(hotel);
            }
        }

        return tempHotels;
    }

    public List<Hotel> searchByCity(String city) {

        List<Hotel> tempHotels = new ArrayList<>();

        for (Hotel hotel : hotels) {
            if (hotel.getCity().toLowerCase().contains(city.toLowerCase())) {
                tempHotels.add(hotel);
            }
        }

        return tempHotels;
    }

    public void remove(int id, ReservationManager reservationManager, RoomManager roomManager) {

        Hotel hotel = search(id);

        if (hotel != null && !reservationManager.hasReservationsForHotel(id)) {

            roomManager.removeAllByHotel(id);
            hotels.remove(hotel);
            hotelStorage.save(hotels);

            System.out.println("Hotel removed successfully.");
        }

        else {
            System.out.println("Hotel cannot be removed or isn't found.");
        }
    }
}