package flc;

import java.util.ArrayList;

public class Member {

    private int id;
    private String name;
    private ArrayList<Booking> bookings;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
        this.bookings = new ArrayList<Booking>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public void addBooking(Booking b) {
        bookings.add(b);
    }

    public String toString() {
        return id + " - " + name;
    }
}
