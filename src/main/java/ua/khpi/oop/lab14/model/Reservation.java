package ua.khpi.oop.lab14.model;
public class Reservation {
    private final String id;
    private final Customer customer;
    private final Room room;
    private ReservationStatus status;

    public Reservation(String id, Customer customer, Room room) {
        this.id = id; this.customer = customer; this.room = room;
        this.status = ReservationStatus.PENDING;
    }
    public Room getRoom() { return room; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    @Override public String toString() {
        return "Reservation{" + "id='" + id + '\'' + ", customer=" + customer + ", room=" + room + ", status=" + status + '}';
    }
}