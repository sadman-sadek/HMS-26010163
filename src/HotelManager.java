import java.util.*;
import java.util.stream.Collectors;

public class HotelManager {
    private final FileManager files = new FileManager();
    private final Rooms rooms = new Rooms(files);
    private final Register register = new Register(files);
    private final BookingManager bookings = new BookingManager(files, rooms, register);
    private final PaymentManager payments = new PaymentManager(files);
    private final CheckOut checkOut = new CheckOut(bookings, payments);

    public void roomMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n--- ROOM MANAGEMENT ---");
            System.out.println("1. View all rooms\n2. View available rooms\n3. Add room\n4. Change room status\n0. Back");
            System.out.print("Choose: ");
            switch (scanner.nextLine().trim()) {
                case "1" -> rooms.displayRooms(rooms.getAllRooms());
                case "2" -> rooms.displayRooms(rooms.getAvailableRooms(Rooms.readPositiveInt(scanner, "Minimum capacity: ")));
                case "3" -> rooms.addRoom(scanner);
                case "4" -> rooms.changeRoomStatus(scanner);
                case "0" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    public void registerGuest(Scanner scanner) {
        int id = register.getAllGuests().stream().mapToInt(Guest::getGuestId).max().orElse(0) + 1;
        register.registerGuest(scanner, id);
    }

    public void viewGuests() {
        System.out.println("\n--- GUEST LIST ---");
        List<Guest> list = register.getAllGuests();
        list.forEach(System.out::println);
        if (list.isEmpty()) System.out.println("No guests registered.");
    }

    public void makeBooking(Scanner scanner) { bookings.createBooking(scanner); }
    public void viewBookings() { bookings.displayBookings(); }

    public void checkIn(Scanner scanner) {
        bookings.updateBookingStatus(scanner, "CHECKED_IN");
    }

    public void checkOut(Scanner scanner) {
        checkOut.processCheckOut(scanner);
    }

    public void viewPayments() { payments.displayPayments(); }

    public void exportReport() {
        List<String> rows = new ArrayList<>();
        rows.add("Booking ID,Guest,Room,Check In,Check Out,Guests,Total,Status");
        for (Booking b : bookings.getAllBookings()) {
            rows.add(String.format("%d,\"%s\",%s,%s,%s,%d,%.2f,%s",
                    b.getBookingId(), b.getGuestName().replace("\"", "\"\""),
                    b.getRoomNumber(), b.getCheckIn(), b.getCheckOut(),
                    b.getNumberOfGuests(), b.getTotalAmount(), b.getStatus()));
        }
        files.exportCsv("booking_report.csv", rows);
        System.out.println("Report exported to booking_report.csv in the project folder.");
    }
}
