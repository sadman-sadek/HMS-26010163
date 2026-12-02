package hotelmanagement;

import java.io.*;

public class DataStore {
    private static final String FILE_NAME = "hotel-data.ser";

    public HotelData load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return createInitialData();

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            return (HotelData) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Saved data could not be read. Starting with sample rooms.");
            return createInitialData();
        }
    }

    public void save(HotelData data) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(data);
        } catch (IOException e) {
            System.out.println("Warning: data could not be saved: " + e.getMessage());
        }
    }

    private HotelData createInitialData() {
        HotelData data = new HotelData();
        data.getRooms().add(new Room(101, "Single", 1800));
        data.getRooms().add(new Room(102, "Single", 1800));
        data.getRooms().add(new Room(201, "Double", 2800));
        data.getRooms().add(new Room(202, "Double", 2800));
        data.getRooms().add(new Room(301, "Deluxe", 4500));
        return data;
    }
}
