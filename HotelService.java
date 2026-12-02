package hotelmanagement;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Scanner;

public class HotelService {
    private HotelData data;
    private DataStore store;

    public HotelService() {
        store = new DataStore();
        data = store.load();
        store.save(data);
    }

    public void showRooms() {
        System.out.println("\nROOM DIRECTORY");
        for (Room room : data.getRooms()) System.out.println(room);
    }

    public void addRoom(Scanner scanner) {
        int number = readInt(scanner, "Room number: ");
        if (findRoom(number) != null) {
            System.out.println("That room number already exists.");
            return;
        }
        String type = readText(scanner, "Room type (Single/Double/Deluxe): ");
        double price = readPositiveDouble(scanner, "Price per night (Tk): ");
        data.getRooms().add(new Room(number, type, price));
        save();
        System.out.println("Room added successfully.");
    }

    public void addGuest(Scanner scanner) {
        String name = readText(scanner, "Guest full name: ");
        String phone = readText(scanner, "Phone number: ");
        String email = readText(scanner, "Email address: ");
        Guest guest = new Guest(data.getNextGuestId(), name, phone, email);
        data.getGuests().add(guest);
        save();
        System.out.println("Guest registered. Guest ID: " + guest.getGuestId());
    }

    public void createBooking(Scanner scanner) {
        if (data.getGuests().isEmpty()) {
            System.out.println("Register a guest before creating a booking.");
            return;
        }
        showGuests();
        int guestId = readInt(scanner, "Enter guest ID: ");
        Guest guest = findGuest(guestId);
        if (guest == null) {
            System.out.println("Guest not found.");
            return;
        }

        showRooms();
        int roomNumber = readInt(scanner, "Choose an available room number: ");
        Room room = findRoom(roomNumber);
        if (room == null || !room.isAvailable()) {
            System.out.println("Room not found or currently occupied.");
            return;
        }

        LocalDate checkIn = readDate(scanner, "Check-in date (YYYY-MM-DD): ");
        LocalDate checkOut = readDate(scanner, "Check-out date (YYYY-MM-DD): ");
        if (!checkOut.isAfter(checkIn)) {
            System.out.println("Check-out must be after check-in.");
            return;
        }

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        double amount = nights * room.getPricePerNight();
        Booking booking = new Booking(data.getNextBookingId(), guestId, roomNumber,
                checkIn, checkOut, amount);
        data.getBookings().add(booking);
        room.setAvailable(false);
        save();

        System.out.println("\nCHECK-IN CONFIRMED");
        System.out.println("Booking ID : " + booking.getBookingId());
        System.out.println("Guest      : " + guest.getName());
        System.out.println("Room       : " + roomNumber + " (" + room.getRoomType() + ")");
        System.out.println("Duration   : " + nights + " night(s)");
        System.out.printf("Total      : Tk %.2f%n", amount);
    }

    public void checkOut(Scanner scanner) {
        showBookings();
        int id = readInt(scanner, "Enter active booking ID to check out: ");
        Booking booking = findBooking(id);
        if (booking == null || !booking.isActive()) {
            System.out.println("Active booking not found.");
            return;
        }
        Guest guest = findGuest(booking.getGuestId());
        Room room = findRoom(booking.getRoomNumber());

        booking.setActive(false);
        if (room != null) room.setAvailable(true);
        save();

        System.out.println("\n========== FINAL BILL ==========");
        System.out.println("Hotel       : Grand Horizon Hotel");
        System.out.println("Booking ID  : " + booking.getBookingId());
        System.out.println("Guest       : " + (guest == null ? "Unknown" : guest.getName()));
        System.out.println("Room        : " + booking.getRoomNumber());
        System.out.println("Check-in    : " + booking.getCheckIn());
        System.out.println("Check-out   : " + booking.getCheckOut());
        System.out.println("Nights      : " + ChronoUnit.DAYS.between(booking.getCheckIn(), booking.getCheckOut()));
        System.out.printf("Amount paid : Tk %.2f%n", booking.getTotalAmount());
        System.out.println("Payment     : Cash / settled");
        System.out.println("================================");
        System.out.println("Check-out completed. Room is now available.");
    }

    public void showGuests() {
        System.out.println("\nGUEST REGISTER");
        if (data.getGuests().isEmpty()) {
            System.out.println("No guests registered.");
            return;
        }
        for (Guest guest : data.getGuests()) System.out.println(guest);
    }

    public void showBookings() {
        System.out.println("\nBOOKING REGISTER");
        if (data.getBookings().isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking booking : data.getBookings()) System.out.println(booking);
    }

    public void showRevenue() {
        double revenue = 0;
        int completed = 0;
        for (Booking booking : data.getBookings()) {
            if (!booking.isActive()) {
                revenue += booking.getTotalAmount();
                completed++;
            }
        }
        System.out.println("\nREVENUE SUMMARY");
        System.out.println("Completed stays: " + completed);
        System.out.printf("Recorded revenue: Tk %.2f%n", revenue);
        System.out.println("(Revenue is counted after check-out.)");
    }

    private Room findRoom(int number) {
        for (Room room : data.getRooms())
            if (room.getRoomNumber() == number) return room;
        return null;
    }

    private Guest findGuest(int id) {
        for (Guest guest : data.getGuests())
            if (guest.getGuestId() == id) return guest;
        return null;
    }

    private Booking findBooking(int id) {
        for (Booking booking : data.getBookings())
            if (booking.getBookingId() == id) return booking;
        return null;
    }

    private int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }

    private double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value > 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter an amount greater than zero.");
        }
    }

    private String readText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private LocalDate readDate(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return LocalDate.parse(scanner.nextLine().trim()); }
            catch (Exception e) { System.out.println("Use the format YYYY-MM-DD."); }
        }
    }

    private void save() { store.save(data); }
}
