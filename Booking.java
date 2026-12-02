import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {
    private int bookingId;
    private int guestId;
    private int roomId;
    private String guestName;
    private String roomNumber;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int numberOfGuests;
    private double totalAmount;
    private String status;

    public Booking(int bookingId, int guestId, int roomId, String guestName,
                   String roomNumber, LocalDate checkIn, LocalDate checkOut,
                   int numberOfGuests, double totalAmount, String status) {
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.roomId = roomId;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.numberOfGuests = numberOfGuests;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public int getBookingId() { return bookingId; }
    public int getGuestId() { return guestId; }
    public int getRoomId() { return roomId; }
    public String getGuestName() { return guestName; }
    public String getRoomNumber() { return roomNumber; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public int getNumberOfGuests() { return numberOfGuests; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public long getNights() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    public String toFileString() {
        return bookingId + "|" + guestId + "|" + roomId + "|" + clean(guestName)
                + "|" + roomNumber + "|" + checkIn + "|" + checkOut + "|"
                + numberOfGuests + "|" + totalAmount + "|" + status;
    }

    private String clean(String s) { return s == null ? "" : s.replace("|", "/"); }

    public static Booking fromFileString(String line) {
        String[] p = line.split("\\|", -1);
        return new Booking(Integer.parseInt(p[0]), Integer.parseInt(p[1]),
                Integer.parseInt(p[2]), p[3], p[4], LocalDate.parse(p[5]),
                LocalDate.parse(p[6]), Integer.parseInt(p[7]),
                Double.parseDouble(p[8]), p[9]);
    }

    @Override
    public String toString() {
        return String.format("%-5d %-18s %-8s %-12s %-12s %-5d %-14.2f %s",
                bookingId, guestName, roomNumber, checkIn, checkOut,
                numberOfGuests, totalAmount, status);
    }
}
