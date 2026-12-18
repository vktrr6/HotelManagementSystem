package ui;

import java.util.Scanner;

public class MainMenu {

    private Scanner scanner;
    private HotelMenu hotelMenu;
    private RoomMenu roomMenu;
    private ReservationMenu reservationMenu;
    private ReportMenu reportMenu;

    public MainMenu(Scanner scanner, HotelMenu hotelMenu, RoomMenu roomMenu,  ReservationMenu reservationMenu, ReportMenu reportMenu) {
        this.scanner = scanner;
        this.hotelMenu = hotelMenu;
        this.roomMenu = roomMenu;
        this.reservationMenu = reservationMenu;
        this.reportMenu = reportMenu;
    }

    public void show() {

        while (true) {

            System.out.println("===== MAIN MENU ===== \n" +
                    "\n" +
                    "1. Manage hotels \n" +
                    "2. Manage rooms \n" +
                    "3. Manage reservations \n" +
                    "4. Reports \n" +
                    "0. Exit \n");

            System.out.print("Select an option: ");
            int option = scanner.nextInt();

            switch (option) {

                case 0 -> {
                    return;
                }

                case 1 -> hotelMenu.show();

                case 2 -> roomMenu.show();

                case 3 -> reservationMenu.show();

                case 4 -> reportMenu.show();

                default -> System.out.println("Invalid option");
            }
        }
    }
}