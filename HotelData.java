package hotelmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class HotelData implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Room> rooms = new ArrayList<Room>();
    private List<Guest> guests = new ArrayList<Guest>();
    private List<Booking> bookings = new ArrayList<Booking>();
    private int nextGuestId = 1001;
    private int nextBookingId = 5001;

    public List<Room> getRooms() { return rooms; }
    public List<Guest> getGuests() { return guests; }
    public List<Booking> getBookings() { return bookings; }
    public int getNextGuestId() { return nextGuestId++; }
    public int getNextBookingId() { return nextBookingId++; }
}
