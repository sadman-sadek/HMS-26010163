package hotelmanagement;

import java.io.Serializable;

public class Guest implements Serializable {
    private static final long serialVersionUID = 1L;
    private int guestId;
    private String name;
    private String phone;
    private String email;

    public Guest(int guestId, String name, String phone, String email) {
        this.guestId = guestId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public int getGuestId() { return guestId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("ID: %-4d | %-22s | Phone: %-15s | Email: %s",
                guestId, name, phone, email);
    }
}
