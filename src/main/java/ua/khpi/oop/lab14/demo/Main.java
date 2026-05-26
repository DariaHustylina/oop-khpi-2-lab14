package ua.khpi.oop.lab14.demo;
import ua.khpi.oop.lab14.model.*;
import ua.khpi.oop.lab14.service.BookingService;
import ua.khpi.oop.lab14.threads.*;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Booking System ===");

        Customer c1 = new Customer("C1", "Ivan");
        Customer c2 = new Customer("C2", "Anna");

        Room r101 = new Room("101", true);
        Room r102 = new Room("102", false); // Вже зайнята

        List<Reservation> reservations = Arrays.asList(
                new Reservation("RES-1", c1, r101),
                new Reservation("RES-2", c2, r102)
        );

        BookingService service = new BookingService();

        VerificationThread vThread = new VerificationThread(reservations, service);
        Thread rThread = new Thread(new ReportTask(reservations, service), "Report-Thread");

        vThread.start();
        rThread.start();

        try {
            vThread.join();
            rThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nAll tasks completed successfully.");
    }
}