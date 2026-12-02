import java.util.Scanner;

public class Login {
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "123";

    public boolean authenticate(Scanner scanner) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("\nAdmin username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Admin password: ");
            String password = scanner.nextLine();

            if (ADMIN_USERNAME.equals(username) && ADMIN_PASSWORD.equals(password)) {
                System.out.println("\nLogin successful. Welcome, Admin!");
                return true;
            }
            System.out.println("Incorrect login. Attempts remaining: " + (3 - attempt));
        }
        return false;
    }
}
