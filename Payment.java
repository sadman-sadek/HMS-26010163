import java.time.LocalDateTime;

public class Payment {
    private int paymentId;
    private int bookingId;
    private double amount;
    private String method;
    private LocalDateTime paymentDate;

    public Payment(int paymentId, int bookingId, double amount, String method,
                   LocalDateTime paymentDate) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.method = method;
        this.paymentDate = paymentDate;
    }

    public int getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }

    public String toFileString() {
        return paymentId + "|" + bookingId + "|" + amount + "|" + method + "|" + paymentDate;
    }

    public static Payment fromFileString(String line) {
        String[] p = line.split("\\|", -1);
        return new Payment(Integer.parseInt(p[0]), Integer.parseInt(p[1]),
                Double.parseDouble(p[2]), p[3], LocalDateTime.parse(p[4]));
    }

    @Override
    public String toString() {
        return paymentId + " | Booking " + bookingId + " | " + String.format("%.2f", amount)
                + " | " + method + " | " + paymentDate;
    }
}
