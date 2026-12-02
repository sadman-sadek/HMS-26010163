import java.util.Scanner;

public class CheckOut {
    private final BookingManager bookings;
    private final PaymentManager payments;

    public CheckOut(BookingManager bookings, PaymentManager payments) {
        this.bookings = bookings; this.payments = payments;
    }

    public void processCheckOut(Scanner scanner) {
        bookings.displayBookings();
        int bookingId = Rooms.readPositiveInt(scanner, "Booking ID to check out: ");
        Booking booking = bookings.getAllBookings().stream()
                .filter(b -> b.getBookingId() == bookingId).findFirst().orElse(null);
        if (booking == null) { System.out.println("Booking not found."); return; }
        if (!booking.getStatus().equals("CHECKED_IN")) {
            System.out.println("Only checked-in bookings can be checked out."); return;
        }
        System.out.printf("\n========== FINAL BILL ==========%nGuest: %s%nRoom: %s%nStay: %d night(s)%nRoom charge: %.2f%n",
                booking.getGuestName(), booking.getRoomNumber(), booking.getNights(), booking.getTotalAmount());
        System.out.print("Payment method (CASH/CARD/MOBILE): ");
        String method = scanner.nextLine().trim().toUpperCase();
        if (!java.util.Set.of("CASH", "CARD", "MOBILE").contains(method)) {
            System.out.println("Invalid payment method."); return;
        }
        payments.addPayment(bookingId, booking.getTotalAmount(), method);
        bookings.updateBookingStatusById(bookingId, "CHECKED_OUT");
        System.out.println("Payment received. Check-out completed successfully.");
    }
}
