public class Guest {
    private int guestId;
    private String name;
    private String phone;
    private String email;
    private String address;

    public Guest(int guestId, String name, String phone, String email, String address) {
        this.guestId = guestId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public int getGuestId() { return guestId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public String toFileString() {
        return guestId + "|" + clean(name) + "|" + clean(phone) + "|"
                + clean(email) + "|" + clean(address);
    }

    private String clean(String value) {
        return value == null ? "" : value.replace("|", "/").replace("\n", " ");
    }

    public static Guest fromFileString(String line) {
        String[] p = line.split("\\|", -1);
        return new Guest(Integer.parseInt(p[0]), p[1], p[2], p[3], p[4]);
    }

    @Override
    public String toString() {
        return guestId + " | " + name + " | " + phone + " | " + email + " | " + address;
    }
}
