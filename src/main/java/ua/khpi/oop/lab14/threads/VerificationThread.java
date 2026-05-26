package ua.khpi.oop.lab14.threads;
import ua.khpi.oop.lab14.model.Reservation;
import ua.khpi.oop.lab14.service.BookingService;
import java.util.List;

public class VerificationThread extends Thread {
    private final List<Reservation> reservations;
    private final BookingService service;

    public VerificationThread(List<Reservation> reservations, BookingService service) {
        this.reservations = reservations;
        this.service = service;
        setName("Verification-Thread");
    }

    @Override
    public void run() {
        System.out.println("[" + getName() + "] Starting reservation verification...");
        for (Reservation res : reservations) {
            try {
                service.verifyReservation(res);
                System.out.println("[" + getName() + "] Processed: " + res);
                Thread.sleep(300); // Імітація тривалого запиту до БД
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[" + getName() + "] Interrupted!");
                return;
            }
        }
        System.out.println("[" + getName() + "] Verification complete.");
    }
}
