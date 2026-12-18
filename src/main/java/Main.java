import manager.HotelManager;
import manager.ReservationManager;
import manager.RoomManager;
import ui.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Managers
        HotelManager hotelManager = new HotelManager();
        RoomManager roomManager = new RoomManager(hotelManager);
        ReservationManager reservationManager = new ReservationManager(roomManager);

        //Menus
        HotelMenu hotelMenu = new HotelMenu(scanner, hotelManager, roomManager, reservationManager);
        RoomMenu roomMenu = new RoomMenu(scanner, hotelManager, roomManager, reservationManager);
        ReservationMenu reservationMenu = new ReservationMenu(scanner, hotelManager, roomManager, reservationManager);
        ReportMenu reportMenu = new ReportMenu(scanner, hotelManager, reservationManager);
        MainMenu mainMenu = new MainMenu(scanner, hotelMenu, roomMenu, reservationMenu, reportMenu);

        mainMenu.show();
    }
}