import java.util.List;
import java.util.Scanner;

public class Register {
    private final FileManager files;

    public Register(FileManager files) { this.files = files; }

    public Guest registerGuest(Scanner scanner, int guestId) {
        System.out.println("\n--- GUEST REGISTRATION ---");
        System.out.print("Full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Address: ");
        String address = scanner.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("Name and phone are required.");
            return null;
        }
        Guest guest = new Guest(guestId, name, phone, email, address);
        files.append("guests.txt", guest.toFileString());
        System.out.println("Guest registered. Guest ID: " + guestId);
        return guest;
    }

    public List<Guest> getAllGuests() {
        return files.read("guests.txt").stream().filter(s -> !s.isBlank())
                .map(Guest::fromFileString).toList();
    }
}
