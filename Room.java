public class Room {
    private int roomId;
    private String roomNumber;
    private String roomType;
    private int capacity;
    private double pricePerNight;
    private String status;

    public Room(int roomId, String roomNumber, String roomType, int capacity,
                double pricePerNight, String status) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
        this.status = status;
    }

    public int getRoomId() { return roomId; }
    public String getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public int getCapacity() { return capacity; }
    public double getPricePerNight() { return pricePerNight; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String toFileString() {
        return roomId + "|" + roomNumber + "|" + roomType + "|" + capacity
                + "|" + pricePerNight + "|" + status;
    }

    public static Room fromFileString(String line) {
        String[] p = line.split("\\|", -1);
        return new Room(Integer.parseInt(p[0]), p[1], p[2],
                Integer.parseInt(p[3]), Double.parseDouble(p[4]), p[5]);
    }

    @Override
    public String toString() {
        return String.format("%-5d %-10s %-12s %-10d %-14.2f %s",
                roomId, roomNumber, roomType, capacity, pricePerNight, status);
    }
}
