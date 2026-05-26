package ua.khpi.oop.lab14.service;
import org.junit.jupiter.api.Test;
import ua.khpi.oop.lab14.model.*;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {
    @Test
    void testVerifyAvailableRoom() {
        BookingService service = new BookingService();
        Reservation res = new Reservation("1", new Customer("1", "A"), new Room("1", true));
        assertTrue(service.verifyReservation(res));
        assertEquals(ReservationStatus.CONFIRMED, res.getStatus());
    }

    @Test
    void testVerifyUnavailableRoom() {
        BookingService service = new BookingService();
        Reservation res = new Reservation("2", new Customer("2", "B"), new Room("2", false));
        assertFalse(service.verifyReservation(res));
        assertEquals(ReservationStatus.REJECTED, res.getStatus());
    }
}