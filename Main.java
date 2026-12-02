package hotelmanagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelService hotel = new HotelService();

        System.out.println("======================================");
        System.out.println("        HOTEL MANAGEMENT SYSTEM       ");
        System.out.println("======================================");
        System.out.println("Please log in to continue.");

        AuthService auth = new AuthService();
        boolean loggedIn = false;
        for (int attempts = 3; attempts > 0; attempts--) {
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            if (auth.login(username, password)) {
                loggedIn = true;
                break;
            }
            System.out.println("Invalid credentials. Attempts remaining: " + (attempts - 1));
        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts. Exiting.");
            scanner.close();
            return;
        }

        System.out.println("\nWelcome, Administrator!");
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1": hotel.showRooms(); break;
                    case "2": hotel.addGuest(scanner); break;
                    case "3": hotel.createBooking(scanner); break;
                    case "4": hotel.checkOut(scanner); break;
                    case "5": hotel.showGuests(); break;
                    case "6": hotel.showBookings(); break;
                    case "7": hotel.showRevenue(); break;
                    case "8": hotel.addRoom(scanner); break;
                    case "0": running = false; break;
                    default: System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Operation could not be completed: " + e.getMessage());
            }
            System.out.println();
        }
        System.out.println("Thank you for using the Hotel Management System.");
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("--------------------------------------");
        System.out.println("1. View all rooms");
        System.out.println("2. Register a guest");
        System.out.println("3. Create booking / Check in");
        System.out.println("4. Check out / Generate bill");
        System.out.println("5. View guests");
        System.out.println("6. View bookings");
        System.out.println("7. View total revenue");
        System.out.println("8. Add a room");
        System.out.println("0. Exit");
        System.out.println("--------------------------------------");
    }
}
