package ui;

import manager.HotelManager;
import manager.ReservationManager;
import manager.RoomManager;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ReservationMenu {

    private Scanner scanner;
    private HotelManager hotelManager;
    private RoomManager roomManager;
    private ReservationManager reservationManager;

    public ReservationMenu(Scanner scanner, HotelManager hotelManager, RoomManager roomManager, ReservationManager reservationManager) {
        this.scanner = scanner;
        this.hotelManager = hotelManager;
        this.roomManager = roomManager;
        this.reservationManager = reservationManager;
    }

    public void show() {

        while (true) {

            System.out.println("===== RESERVATION MENU ===== \n" +
                    "\n" +
                    "1. Add reservation \n" +
                    "2. Show all reservations \n" +
                    "3. Show reservation by ID \n" +
                    "4. Search reservations by client name \n" +
                    "5. Edit reservation \n" +
                    "6. Delete reservation \n" +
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

    public void add() {

        scanner.nextLine();

        System.out.print("Enter client name: ");
        String clientName = scanner.nextLine();

        roomManager.printAll();
        System.out.print("Enter room ID: ");
        int roomId = scanner.nextInt();

        scanner.nextLine();

        LocalDate checkIn;

        while (true) {
            System.out.print("Enter check-in date (yyyy-MM-dd): ");

            try {
                checkIn = LocalDate.parse(scanner.nextLine());
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date! Please use yyyy-MM-dd.");
            }
        }

        LocalDate checkOut;

        while (true) {
            System.out.print("Enter check-out date (yyyy-MM-dd): ");

            try {
                checkOut = LocalDate.parse(scanner.nextLine());
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date! Please use yyyy-MM-dd.");
            }
        }

        System.out.print("Enter the number of guests: ");
        int guestNumber = scanner.nextInt();

        reservationManager.add(clientName, roomId, checkIn, checkOut, guestNumber);
    }

    public void printAll() {

        reservationManager.printAll();
    }

    public void print() {

        reservationManager.printAll();
        System.out.print("Enter the reservation ID: ");
        int reservationId = scanner.nextInt();

        reservationManager.print(reservationId);
    }

    public void search() {

        System.out.println("What do you want to search a reservation by: \n" +
                "1. Client name \n" +
                "0. Back \n");

        System.out.print("Select an option: ");
        int option = scanner.nextInt();

        switch (option) {

            case 0 -> {}

            case 1 -> {

                scanner.nextLine();

                System.out.print("Enter client name: ");
                String clientName = scanner.nextLine();

                reservationManager.searchByClientName(clientName);
            }

            default -> System.out.println("Invalid option");
        }
    }

    public void edit() {

        System.out.println("What do you want to edit: \n" +
                "1. Client name \n" +
                "2. Room \n" +
                "3. Check-in date \n" +
                "4. Check-out date \n" +
                "5. Number of guests\n" +
                "0. Back \n");

        System.out.print("Select an option: ");
        int option = scanner.nextInt();

        switch (option) {

            case 0 -> {}

            case 1 -> {

                reservationManager.printAll();
                System.out.print("Enter the reservation ID: ");
                int reservationId = scanner.nextInt();

                scanner.nextLine();

                System.out.print("Enter client name: ");
                String clientName = scanner.nextLine();

                reservationManager.editClientName(reservationId, clientName);
            }

            case 2 -> {

                reservationManager.printAll();
                System.out.print("Enter the reservation ID: ");
                int reservationId = scanner.nextInt();

                roomManager.printAll();
                System.out.print("Enter new room ID: ");
                int roomId = scanner.nextInt();

                reservationManager.editRoom(reservationId, roomId);
            }

            case 3 -> {

                reservationManager.printAll();
                System.out.print("Enter the reservation ID: ");
                int reservationId = scanner.nextInt();

                System.out.print("Enter check-in date (yyyy-MM-dd): ");
                String stringCheckIn = scanner.next();
                LocalDate checkIn = LocalDate.parse(stringCheckIn);

                reservationManager.editCheckInDate(reservationId, checkIn);
            }

            case 4 -> {

                reservationManager.printAll();
                System.out.print("Enter the reservation ID: ");
                int reservationId = scanner.nextInt();

                System.out.print("Enter check-out date (yyyy-MM-dd): ");
                String stringCheckOut = scanner.next();
                LocalDate checkOut = LocalDate.parse(stringCheckOut);

                reservationManager.editCheckOutDate(reservationId, checkOut);
            }

            case 5 -> {

                reservationManager.printAll();
                System.out.print("Enter the reservation ID: ");
                int reservationId = scanner.nextInt();

                System.out.print("Enter the number of guests: ");
                int guestNumber = scanner.nextInt();

                reservationManager.editGuestNumber(reservationId, guestNumber);
            }

            default ->  System.out.println("Invalid option");
        }
    }

    public void remove() {

        reservationManager.printAll();
        System.out.print("Enter the reservation ID: ");
        int reservationId = scanner.nextInt();

        reservationManager.remove(reservationId);
    }
}