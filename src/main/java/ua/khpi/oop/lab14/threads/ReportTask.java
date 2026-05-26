package ua.khpi.oop.lab14.threads;

import ua.khpi.oop.lab14.model.Reservation;
import ua.khpi.oop.lab14.service.BookingService;
import java.util.List;

public class ReportTask implements Runnable {
    private final List<Reservation> reservations;
    private final BookingService service;

    public ReportTask(List<Reservation> reservations, BookingService service) {
        this.reservations = reservations;
        this.service = service;
    }

    @Override
    public void run() {
        String tName = Thread.currentThread().getName();
        System.out.println("[" + tName + "] Starting occupancy analysis...");
        try {
            Thread.sleep(1000); // Очікування, поки частина заявок обробиться
            String report = service.buildOccupancyReport(reservations);
            System.out.println("[" + tName + "] Generated " + report);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("[" + tName + "] Interrupted!");
        }
    }
}