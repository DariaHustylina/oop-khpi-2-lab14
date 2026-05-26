package ua.khpi.oop.lab14.service;
import ua.khpi.oop.lab14.model.Reservation;
import ua.khpi.oop.lab14.model.ReservationStatus;
import java.util.List;

public class BookingService {
    // Детермінована логіка для перевірки та підтвердження
    public boolean verifyReservation(Reservation res) {
        if (res.getRoom().isAvailable()) {
            res.setStatus(ReservationStatus.CONFIRMED);
            res.getRoom().setAvailable(false); // Імітація заняття кімнати
            return true;
        } else {
            res.setStatus(ReservationStatus.REJECTED);
            return false;
        }
    }

    public String buildOccupancyReport(List<Reservation> reservations) {
        long confirmed = reservations.stream()
                .filter(r -> r.getStatus() == ReservationStatus.CONFIRMED).count();
        return String.format("Occupancy Report: %d out of %d reservations confirmed.",
                confirmed, reservations.size());
    }
}