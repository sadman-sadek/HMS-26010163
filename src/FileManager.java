import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileManager {
    private final Path dataDirectory = Paths.get("data");

    public FileManager() {
        try {
            Files.createDirectories(dataDirectory);
            createIfMissing("rooms.txt");
            createIfMissing("guests.txt");
            createIfMissing("bookings.txt");
            createIfMissing("payments.txt");
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize data files: " + e.getMessage());
        }
    }

    private void createIfMissing(String name) throws IOException {
        Path file = dataDirectory.resolve(name);
        if (Files.notExists(file)) Files.createFile(file);
    }

    public List<String> read(String fileName) {
        try {
            return Files.readAllLines(dataDirectory.resolve(fileName));
        } catch (IOException e) {
            throw new RuntimeException("Could not read " + fileName, e);
        }
    }

    public void append(String fileName, String line) {
        try {
            Files.writeString(dataDirectory.resolve(fileName), line + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new RuntimeException("Could not save data to " + fileName, e);
        }
    }

    public void overwrite(String fileName, List<String> lines) {
        try {
            Files.write(dataDirectory.resolve(fileName), lines);
        } catch (IOException e) {
            throw new RuntimeException("Could not update " + fileName, e);
        }
    }

    public void exportCsv(String fileName, List<String> lines) {
        try {
            Files.write(Paths.get(fileName), lines);
        } catch (IOException e) {
            throw new RuntimeException("Could not export report.", e);
        }
    }
}
