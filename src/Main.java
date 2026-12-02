import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelManager hotel = new HotelManager();
        Login login = new Login();

        System.out.println("====================================");
        System.out.println("       HOTEL MANAGEMENT SYSTEM");
        System.out.println("====================================");

        if (!login.authenticate(scanner)) {
            System.out.println("Login failed. Program closed.");
            scanner.close();
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Room Management");
            System.out.println("2. Guest Registration");
            System.out.println("3. View Guests");
            System.out.println("4. Make Booking");
            System.out.println("5. View Bookings");
            System.out.println("6. Check In");
            System.out.println("7. Check Out / Cash Out");
            System.out.println("8. View Payments");
            System.out.println("9. Export Booking Report");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> hotel.roomMenu(scanner);
                    case "2" -> hotel.registerGuest(scanner);
                    case "3" -> hotel.viewGuests();
                    case "4" -> hotel.makeBooking(scanner);
                    case "5" -> hotel.viewBookings();
                    case "6" -> hotel.checkIn(scanner);
                    case "7" -> hotel.checkOut(scanner);
                    case "8" -> hotel.viewPayments();
                    case "9" -> hotel.exportReport();
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Thank you for using the system.");
        scanner.close();
    }
}
