package hotelmanagement;

import java.io.Serializable;
import java.time.LocalDate;

public class Booking implements Serializable {
    private static final long serialVersionUID = 1L;
    private int bookingId;
    private int guestId;
    private int roomNumber;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalAmount;
    private boolean active;

    public Booking(int bookingId, int guestId, int roomNumber,
                   LocalDate checkIn, LocalDate checkOut, double totalAmount) {
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalAmount = totalAmount;
        this.active = true;
    }

    public int getBookingId() { return bookingId; }
    public int getGuestId() { return guestId; }
    public int getRoomNumber() { return roomNumber; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public double getTotalAmount() { return totalAmount; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return String.format("Booking %-4d | Guest %-4d | Room %-4d | %s to %s | Tk %.2f | %s",
                bookingId, guestId, roomNumber, checkIn, checkOut, totalAmount,
                active ? "Active" : "Completed");
    }
}
