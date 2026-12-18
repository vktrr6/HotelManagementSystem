package ui;

import manager.HotelManager;
import manager.ReservationManager;
import model.Hotel;

import java.util.Scanner;

public class ReportMenu {

    private Scanner scanner;
    private HotelManager hotelManager;
    private ReservationManager reservationManager;

    public ReportMenu(Scanner scanner, HotelManager hotelManager, ReservationManager reservationManager) {
        this.scanner = scanner;
        this.hotelManager = hotelManager;
        this.reservationManager = reservationManager;
    }

    public void show() {

        while (true) {

        System.out.println("===== REPORT MENU ===== \n" +
                "\n" +
                "1. Monthly reservation report \n" +
                "0. Back \n");

        System.out.print("Pick an option: ");
        int option = scanner.nextInt();

        switch (option) {

            case 0 -> {
                return;
            }

            case 1 -> report();

            default -> System.out.println("Invalid option");
            }
        }
    }

    public void report() {

        hotelManager.printAll();

        System.out.print("Enter the ID of the hotel you want: ");

        int hotelId = scanner.nextInt();

        Hotel hotel = hotelManager.search(hotelId);

        if (hotel == null) {
            System.out.println("Hotel not found");
            return;
        }

        System.out.print("Enter starting year: ");
        int startYear = scanner.nextInt();

        System.out.print("Enter starting month: ");
        int startMonth = scanner.nextInt();

        System.out.print("Enter ending year: ");
        int endYear = scanner.nextInt();

        System.out.print("Enter ending month: ");
        int endMonth = scanner.nextInt();

        reservationManager.printReport(hotelId, startYear, startMonth, endYear, endMonth);
    }
}