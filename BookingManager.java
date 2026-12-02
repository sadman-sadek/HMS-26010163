import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class BookingManager {
    private final FileManager files;
    private final Rooms rooms;
    private final Register register;

    public BookingManager(FileManager files, Rooms rooms, Register register) {
        this.files = files; this.rooms = rooms; this.register = register;
    }

    public List<Booking> getAllBookings() {
        return files.read("bookings.txt").stream().filter(s -> !s.isBlank())
                .map(Booking::fromFileString).toList();
    }

    public void createBooking(Scanner scanner) {
        List<Guest> guests = register.getAllGuests();
        if (guests.isEmpty()) { System.out.println("Register a guest first."); return; }
        System.out.println("\n--- REGISTERED GUESTS ---");
        guests.forEach(System.out::println);
        int guestId = Rooms.readPositiveInt(scanner, "Guest ID: ");
        Guest guest = guests.stream().filter(g -> g.getGuestId() == guestId).findFirst().orElse(null);
        if (guest == null) { System.out.println("Guest ID not found."); return; }

        int count = Rooms.readPositiveInt(scanner, "Number of guests: ");
        List<Room> available = rooms.getAvailableRooms(count);
        rooms.displayRooms(available);
        if (available.isEmpty()) return;
        int roomId = Rooms.readPositiveInt(scanner, "Select room ID: ");
        Room room = available.stream().filter(r -> r.getRoomId() == roomId).findFirst().orElse(null);
        if (room == null) { System.out.println("Invalid room selection."); return; }

        LocalDate in = readDate(scanner, "Check-in date (YYYY-MM-DD): ");
        LocalDate out = readDate(scanner, "Check-out date (YYYY-MM-DD): ");
        if (!out.isAfter(in) || in.isBefore(LocalDate.now())) {
            System.out.println("Dates are invalid. Check-out must be after check-in and check-in cannot be in the past.");
            return;
        }
        boolean conflict = getAllBookings().stream().anyMatch(b ->
                b.getRoomId() == roomId && !Set.of("CANCELLED", "CHECKED_OUT").contains(b.getStatus())
                && in.isBefore(b.getCheckOut()) && out.isAfter(b.getCheckIn()));
        if (conflict) { System.out.println("This room is already booked for those dates."); return; }

        long nights = ChronoUnit.DAYS.between(in, out);
        double total = nights * room.getPricePerNight();
        int id = getAllBookings().stream().mapToInt(Booking::getBookingId).max().orElse(0) + 1;
        Booking booking = new Booking(id, guestId, roomId, guest.getName(), room.getRoomNumber(),
                in, out, count, total, "BOOKED");
        files.append("bookings.txt", booking.toFileString());
        System.out.printf("Booking successful! Booking ID: %d | Nights: %d | Estimated bill: %.2f%n", id, nights, total);
    }

    public void displayBookings() {
        System.out.println("\nID    Guest              Room     Check-in     Check-out    Guests  Total          Status");
        List<Booking> list = getAllBookings();
        list.forEach(System.out::println);
        if (list.isEmpty()) System.out.println("No bookings found.");
    }

    public void updateBookingStatus(Scanner scanner, String newStatus) {
        displayBookings();
        int id = Rooms.readPositiveInt(scanner, "Booking ID: ");
        List<Booking> list = getAllBookings();
        Booking selected = list.stream().filter(b -> b.getBookingId() == id).findFirst().orElse(null);
        if (selected == null) { System.out.println("Booking not found."); return; }
        if (Set.of("CANCELLED", "CHECKED_OUT").contains(selected.getStatus())) {
            System.out.println("This booking is already closed."); return;
        }
        selected.setStatus(newStatus);
        files.overwrite("bookings.txt", list.stream().map(Booking::toFileString).toList());
        updateRoomStatus(selected.getRoomId(), newStatus.equals("CHECKED_IN") ? "OCCUPIED" : "AVAILABLE");
        System.out.println("Booking status updated to " + newStatus + ".");
    }

    public void updateBookingStatusById(int bookingId, String newStatus) {
        List<Booking> list = getAllBookings();
        Booking selected = list.stream().filter(b -> b.getBookingId() == bookingId).findFirst().orElse(null);
        if (selected == null) throw new IllegalArgumentException("Booking not found.");
        selected.setStatus(newStatus);
        files.overwrite("bookings.txt", list.stream().map(Booking::toFileString).toList());
        updateRoomStatus(selected.getRoomId(), "AVAILABLE");
    }

    private void updateRoomStatus(int roomId, String status) {
        List<Room> list = rooms.getAllRooms();
        for (Room room : list) if (room.getRoomId() == roomId) room.setStatus(status);
        files.overwrite("rooms.txt", list.stream().map(Room::toFileString).toList());
    }

    private LocalDate readDate(Scanner scanner, String prompt) {
        while (true) {
            try { System.out.print(prompt); return LocalDate.parse(scanner.nextLine().trim()); }
            catch (Exception e) { System.out.println("Enter date in YYYY-MM-DD format."); }
        }
    }
}
