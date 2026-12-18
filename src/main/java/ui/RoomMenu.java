package ui;

import manager.HotelManager;
import manager.ReservationManager;
import manager.RoomManager;
import model.RoomType;

import java.math.BigDecimal;
import java.util.Scanner;

public class RoomMenu {

    private Scanner scanner;
    private HotelManager hotelManager;
    private RoomManager roomManager;
    private ReservationManager reservationManager;

    public RoomMenu(Scanner scanner, HotelManager hotelManager, RoomManager roomManager, ReservationManager reservationManager) {
        this.scanner = scanner;
        this.hotelManager = hotelManager;
        this.roomManager = roomManager;
        this.reservationManager = reservationManager;
    }

    public void show() {

        while (true) {

            System.out.println("===== ROOM MENU ===== \n" +
                    "\n" +
                    "1. Add room \n" +
                    "2. Show all rooms \n" +
                    "3. Show room by ID \n" +
                    "4. Search rooms \n" +
                    "5. Edit room \n" +
                    "6. Delete room \n" +
                    "0. Back \n");

            System.out.print("Select an option: ");
            int option = scanner.nextInt();

            switch (option) {

                case 0 -> {
                    return;
                }

                case 1 -> add();

                case 2 -> printAll();

                case 3 -> print();

                case 4 -> search();

                case 5 -> edit();

                case 6 -> remove();

                default -> System.out.println("Invalid option");
            }
        }
    }

    private RoomType selectRoomType() {

        System.out.println("Room types: \n" +
                "1. SINGLE \n" +
                "2. DOUBLE \n" +
                "3. APARTMENT");

        System.out.print("Select room type: ");
        int option = scanner.nextInt();

        if (option < 1 || option > RoomType.values().length) {

            System.out.println("Invalid room type");
            return null;
        }

        return RoomType.values()[option - 1];
    }

    public void add() {

        scanner.nextLine();

        System.out.print("Enter the room number: ");
        int roomNumber = scanner.nextInt();

        RoomType roomType = selectRoomType();

        System.out.print("Enter the capacity of the room: ");
        int roomCapacity = scanner.nextInt();

        System.out.print("Enter the price of the room: ");
        BigDecimal roomPrice = new BigDecimal(scanner.next());

        hotelManager.printAll();
        System.out.print("Enter the ID of the hotel you want ot put the room in: ");
        int hotelId = scanner.nextInt();

        roomManager.add(roomNumber, roomType, roomCapacity, roomPrice, hotelId);
    }

    public void printAll() {

        roomManager.printAll();
    }

    public void print() {

        roomManager.printAll();
        System.out.print("Enter the room ID: ");
        int roomId = scanner.nextInt();

        roomManager.print(roomId);
    }

    public void search() {

        System.out.println("What do you want to search a room by: \n" +
                "1. Type \n" +
                "2. Capacity \n" +
                "3. Hotel \n" +
                "0. Back \n");

        System.out.print("Select an option: ");
        int option = scanner.nextInt();

        scanner.nextLine();

        switch (option) {

            case 0 -> {}

            case 1 -> {

                RoomType roomType = selectRoomType();

                roomManager.searchByType(roomType);
            }

            case 2 -> {

                System.out.print("Enter the capacity of the room: ");
                int capacity = scanner.nextInt();

                roomManager.searchByCapacity(capacity);
            }

            case 3 -> {

                hotelManager.printAll();
                System.out.print("Enter the hotel ID: ");
                int hotelId = scanner.nextInt();

                roomManager.searchByHotel(hotelId);
            }

            default -> System.out.println("Invalid option");
        }
    }

    public void edit() {

        System.out.println("What do you want ot edit: \n" +
                "1. Number \n" +
                "2. Type \n" +
                "3. Capacity \n" +
                "4. Price \n" +
                "0. Back \n");

        System.out.print("Select an option: ");
        int option = scanner.nextInt();

        switch (option) {

            case 0 -> {}

            case 1 -> {

                roomManager.printAll();
                System.out.print("Enter the room ID: ");
                int roomId = scanner.nextInt();

                System.out.print("Enter the new room number: ");
                int roomNumber = scanner.nextInt();

                roomManager.editNumber(roomId, roomNumber);
            }

            case 2 -> {

                roomManager.printAll();
                System.out.print("Enter the room ID: ");
                int roomId = scanner.nextInt();

                RoomType roomType = selectRoomType();

                roomManager.editType(roomId, roomType);
            }

            case 3 -> {

                roomManager.printAll();
                System.out.print("Enter the room ID: ");
                int roomId = scanner.nextInt();

                System.out.print("Enter the room capacity: ");
                int roomCapacity = scanner.nextInt();

                roomManager.editCapacity(roomId, roomCapacity);
            }

            case 4 -> {

                roomManager.printAll();
                System.out.print("Enter the room ID: ");
                int roomId = scanner.nextInt();

                System.out.print("Enter the room price: ");
                BigDecimal roomPrice = new BigDecimal(scanner.next());

                roomManager.editPrice(roomId, roomPrice);
            }

            default -> System.out.println("Invalid option");
        }
    }

    public void remove() {

        roomManager.printAll();
        System.out.print("Enter the room ID: ");
        int roomId = scanner.nextInt();

        roomManager.remove(roomId, reservationManager);
    }
}