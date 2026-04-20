package flc;

import java.util.ArrayList;
import java.util.HashMap;

public class FLCSystem {

    private ArrayList<Member> members;
    private ArrayList<Lesson> lessons;
    private ArrayList<Booking> bookings;
    private int nextBookingId;

    public FLCSystem() {
        members = new ArrayList<Member>();
        lessons = new ArrayList<Lesson>();
        bookings = new ArrayList<Booking>();
        nextBookingId = 1;
    }

    // ---- member management ----

    public void addMember(Member m) {
        members.add(m);
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public Member getMemberById(int id) {
        for (Member m : members) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    // ---- lesson / timetable ----

    public void addLesson(Lesson l) {
        lessons.add(l);
    }

    public ArrayList<Lesson> getLessons() {
        return lessons;
    }

    public Lesson getLessonById(int id) {
        for (Lesson l : lessons) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }

    public ArrayList<Lesson> getLessonsByDay(String day) {
        ArrayList<Lesson> result = new ArrayList<Lesson>();
        for (Lesson l : lessons) {
            if (l.getDay().equalsIgnoreCase(day)) {
                result.add(l);
            }
        }
        return result;
    }

    public ArrayList<Lesson> getLessonsByExerciseType(ExerciseType type) {
        ArrayList<Lesson> result = new ArrayList<Lesson>();
        for (Lesson l : lessons) {
            if (l.getExerciseType() == type) {
                result.add(l);
            }
        }
        return result;
    }

    public ArrayList<Lesson> getLessonsByMonth(int month) {
        ArrayList<Lesson> result = new ArrayList<Lesson>();
        for (Lesson l : lessons) {
            if (l.getMonth() == month) {
                result.add(l);
            }
        }
        return result;
    }

    // ---- booking operations ----

    public Booking bookLesson(Member member, Lesson lesson) {
        // check if lesson has space
        if (lesson.isFull()) {
            return null;
        }

        // check for duplicate - can't rebook a lesson already booked or attended
        // (cancelled bookings are allowed to be rebooked since the seat was released)
        for (Booking b : member.getBookings()) {
            if (b.getLesson().getId() == lesson.getId()
                    && b.getStatus() != BookingStatus.CANCELLED) {
                return null;
            }
        }

        // check for time conflict - same date and same time slot
        for (Booking b : member.getBookings()) {
            if (b.isActive()
                    && b.getLesson().getDate().equals(lesson.getDate())
                    && b.getLesson().getTimeSlot() == lesson.getTimeSlot()) {
                return null;
            }
        }

        Booking booking = new Booking(nextBookingId, member, lesson);
        nextBookingId++;
        bookings.add(booking);
        member.addBooking(booking);
        lesson.addMember(member);
        return booking;
    }

    public boolean changeBooking(Booking booking, Lesson newLesson) {
        // can only change an active booking
        if (!booking.isActive()) {
            return false;
        }

        // new lesson must have space
        if (newLesson.isFull()) {
            return false;
        }

        // cannot change to the same lesson
        if (booking.getLesson().getId() == newLesson.getId()) {
            return false;
        }

        Member member = booking.getMember();

        // check the member doesn't already have a booking for the new lesson
        // (same rule as bookLesson: block if booked, changed, or attended; allow if cancelled)
        for (Booking b : member.getBookings()) {
            if (b.getId() != booking.getId()
                    && b.getLesson().getId() == newLesson.getId()
                    && b.getStatus() != BookingStatus.CANCELLED) {
                return false;
            }
        }

        // check for time conflict with other bookings
        for (Booking b : member.getBookings()) {
            if (b.getId() != booking.getId()
                    && b.isActive()
                    && b.getLesson().getDate().equals(newLesson.getDate())
                    && b.getLesson().getTimeSlot() == newLesson.getTimeSlot()) {
                return false;
            }
        }

        // release seat on old lesson
        booking.getLesson().removeMember(member);

        // update booking to new lesson
        booking.setLesson(newLesson);
        booking.setStatus(BookingStatus.CHANGED);
        newLesson.addMember(member);
        return true;
    }

    public boolean cancelBooking(Booking booking) {
        if (!booking.isActive()) {
            return false;
        }
        booking.getLesson().removeMember(booking.getMember());
        booking.setStatus(BookingStatus.CANCELLED);
        return true;
    }

    public boolean attendLesson(Booking booking, String comment, int rating) {
        if (!booking.isActive()) {
            return false;
        }
        Review review = new Review(comment, rating);
        booking.setReview(review);
        booking.setStatus(BookingStatus.ATTENDED);
        return true;
    }

    // ---- booking retrieval ----

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public Booking getBookingById(int id) {
        for (Booking b : bookings) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public ArrayList<Booking> getActiveBookingsForMember(Member member) {
        ArrayList<Booking> result = new ArrayList<Booking>();
        for (Booking b : member.getBookings()) {
            if (b.isActive()) {
                result.add(b);
            }
        }
        return result;
    }

    // ---- report helpers ----

    public ArrayList<Booking> getAttendedBookingsForLesson(Lesson lesson) {
        ArrayList<Booking> result = new ArrayList<Booking>();
        for (Booking b : bookings) {
            if (b.getLesson().getId() == lesson.getId()
                    && b.getStatus() == BookingStatus.ATTENDED) {
                result.add(b);
            }
        }
        return result;
    }

    public int getAttendeeCount(Lesson lesson) {
        int count = 0;
        for (Booking b : bookings) {
            if (b.getLesson().getId() == lesson.getId()
                    && b.getStatus() == BookingStatus.ATTENDED) {
                count++;
            }
        }
        return count;
    }

    public double getAverageRating(Lesson lesson) {
        int total = 0;
        int count = 0;
        for (Booking b : bookings) {
            if (b.getLesson().getId() == lesson.getId()
                    && b.getStatus() == BookingStatus.ATTENDED
                    && b.getReview() != null) {
                total += b.getReview().getRating();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return (double) total / count;
    }

    public HashMap<ExerciseType, Double> getIncomeByExerciseTypeForMonth(int month) {
        HashMap<ExerciseType, Double> income = new HashMap<ExerciseType, Double>();

        // initialise all types to 0
        for (ExerciseType type : ExerciseType.values()) {
            income.put(type, 0.0);
        }

        // add income for each attended booking in the given month
        for (Booking b : bookings) {
            if (b.getStatus() == BookingStatus.ATTENDED
                    && b.getLesson().getMonth() == month) {
                ExerciseType t = b.getLesson().getExerciseType();
                income.put(t, income.get(t) + t.getPrice());
            }
        }
        return income;
    }

    public int getNextBookingId() {
        return nextBookingId;
    }
}
