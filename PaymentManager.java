import java.time.LocalDateTime;
import java.util.List;

public class PaymentManager {
    private final FileManager files;

    public PaymentManager(FileManager files) { this.files = files; }

    public void addPayment(int bookingId, double amount, String method) {
        int id = getAllPayments().stream().mapToInt(Payment::getPaymentId).max().orElse(0) + 1;
        files.append("payments.txt", new Payment(id, bookingId, amount, method, LocalDateTime.now()).toFileString());
    }

    public List<Payment> getAllPayments() {
        return files.read("payments.txt").stream().filter(s -> !s.isBlank())
                .map(Payment::fromFileString).toList();
    }

    public void displayPayments() {
        System.out.println("\n--- PAYMENT HISTORY ---");
        List<Payment> list = getAllPayments();
        list.forEach(System.out::println);
        if (list.isEmpty()) System.out.println("No payments recorded.");
        double total = list.stream().mapToDouble(Payment::getAmount).sum();
        System.out.printf("Total received: %.2f%n", total);
    }
}
