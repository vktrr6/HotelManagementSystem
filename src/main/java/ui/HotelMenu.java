package ui;

import manager.HotelManager;
import manager.ReservationManager;
import manager.RoomManager;

import java.util.Scanner;

public class HotelMenu {

    private Scanner scanner;
    private HotelManager hotelManager;
    private RoomManager roomManager;
    private ReservationManager reservationManager;

    public HotelMenu(Scanner scanner, HotelManager hotelManager, RoomManager roomManager, ReservationManager reservationManager) {
        this.scanner = scanner;
        this.hotelManager = hotelManager;
        this.roomManager = roomManager;
        this.reservationManager = reservationManager;
    }

    public void show() {

        while (true) {

            System.out.println("===== HOTEL MENU ===== \n" +
                    "\n" +
                    "1. Add hotel \n" +
                    "2. Show all hotels \n" +
                    "3. Show hotel by ID \n" +
                    "4. Search hotels \n" +
                    "5. Delete hotel \n" +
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

                case 5 -> remove();

                default -> System.out.println("Invalid option");
            }
        }
    }

    public void add() {

        scanner.nextLine();

        System.out.print("Enter the name of the hotel: ");
        String hotelName = scanner.nextLine();

        System.out.print("Enter the city of the hotel: ");
        String hotelCity = scanner.nextLine();

        hotelManager.add(hotelName, hotelCity);
    }

    public void printAll() {

        hotelManager.printAll();
    }

    public void print() {

        hotelManager.printAll();
        System.out.print("Enter the hotel ID: ");
        int hotelId = scanner.nextInt();

        hotelManager.print(hotelId);
    }

    public void search() {

        System.out.println("What do you want to search a hotel by: \n" +
                "1. Name \n" +
                "2. City \n" +
                "0. Back \n");

        System.out.print("Select an option: ");
        int option = scanner.nextInt();

        scanner.nextLine();

        switch (option) {

            case 0 -> {}

            case 1 -> {

                System.out.print("Enter the name of the hotel: ");
                String hotelName = scanner.nextLine();

                hotelManager.searchByName(hotelName);
            }
            case 2 -> {

                System.out.print("Enter the city of the hotel: ");
                String hotelCity = scanner.nextLine();

                hotelManager.searchByCity(hotelCity);
            }

            default -> System.out.println("Invalid option");
        }
    }

    public void remove() {

        hotelManager.printAll();
        System.out.print("Enter the hotel ID: ");
        int hotelId = scanner.nextInt();

        hotelManager.remove(hotelId, reservationManager, roomManager);
    }
}