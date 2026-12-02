import java.util.*;
import java.util.stream.Collectors;

public class Rooms {
    private final FileManager files;

    public Rooms(FileManager files) {
        this.files = files;
        if (files.read("rooms.txt").isEmpty()) {
            files.append("rooms.txt", new Room(1, "101", "SINGLE", 1, 1800, "AVAILABLE").toFileString());
            files.append("rooms.txt", new Room(2, "102", "DOUBLE", 2, 2800, "AVAILABLE").toFileString());
            files.append("rooms.txt", new Room(3, "201", "DELUXE", 3, 4200, "AVAILABLE").toFileString());
            files.append("rooms.txt", new Room(4, "202", "SUITE", 4, 6500, "AVAILABLE").toFileString());
        }
    }

    public List<Room> getAllRooms() {
        return files.read("rooms.txt").stream().filter(s -> !s.isBlank())
                .map(Room::fromFileString).collect(Collectors.toList());
    }

    public List<Room> getAvailableRooms(int guests) {
        return getAllRooms().stream()
                .filter(r -> r.getStatus().equals("AVAILABLE") && r.getCapacity() >= guests)
                .collect(Collectors.toList());
    }

    public void displayRooms(List<Room> rooms) {
        System.out.println("\nID    Room No.   Type         Capacity  Price/Night   Status");
        for (Room room : rooms) System.out.println(room);
        if (rooms.isEmpty()) System.out.println("No rooms found.");
    }

    public void addRoom(Scanner scanner) {
        System.out.print("Room number: ");
        String number = scanner.nextLine().trim();
        if (getAllRooms().stream().anyMatch(r -> r.getRoomNumber().equalsIgnoreCase(number))) {
            System.out.println("That room number already exists.");
            return;
        }
        System.out.print("Room type: ");
        String type = scanner.nextLine().trim().toUpperCase();
        int capacity = readPositiveInt(scanner, "Capacity: ");
        double price = readPositiveDouble(scanner, "Price per night: ");
        int id = getAllRooms().stream().mapToInt(Room::getRoomId).max().orElse(0) + 1;
        files.append("rooms.txt", new Room(id, number, type, capacity, price, "AVAILABLE").toFileString());
        System.out.println("Room added successfully.");
    }

    public void changeRoomStatus(Scanner scanner) {
        displayRooms(getAllRooms());
        int id = readPositiveInt(scanner, "Room ID: ");
        System.out.print("New status (AVAILABLE/OCCUPIED/MAINTENANCE): ");
        String status = scanner.nextLine().trim().toUpperCase();
        if (!Set.of("AVAILABLE", "OCCUPIED", "MAINTENANCE").contains(status)) {
            System.out.println("Invalid status.");
            return;
        }
        List<Room> list = getAllRooms();
        boolean found = false;
        for (Room room : list) {
            if (room.getRoomId() == id) { room.setStatus(status); found = true; }
        }
        if (!found) { System.out.println("Room not found."); return; }
        files.overwrite("rooms.txt", list.stream().map(Room::toFileString).toList());
        System.out.println("Room status updated.");
    }

    static int readPositiveInt(Scanner s, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int n = Integer.parseInt(s.nextLine().trim());
                if (n > 0) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter a positive whole number.");
        }
    }

    static double readPositiveDouble(Scanner s, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double n = Double.parseDouble(s.nextLine().trim());
                if (n > 0 && Double.isFinite(n)) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter a valid positive amount.");
        }
    }
}
