package flc;

public class Booking {

    private int id;
    private Member member;
    private Lesson lesson;
    private BookingStatus status;
    private Review review;

    public Booking(int id, Member member, Lesson lesson) {
        this.id = id;
        this.member = member;
        this.lesson = lesson;
        this.status = BookingStatus.BOOKED;
        this.review = null;
    }

    public int getId() { return id; }
    public Member getMember() { return member; }
    public Lesson getLesson() { return lesson; }
    public BookingStatus getStatus() { return status; }
    public Review getReview() { return review; }

    public void setLesson(Lesson lesson) { this.lesson = lesson; }
    public void setStatus(BookingStatus status) { this.status = status; }
    public void setReview(Review review) { this.review = review; }

    // a booking is active if the member still holds a seat (not attended or cancelled)
    public boolean isActive() {
        return status == BookingStatus.BOOKED || status == BookingStatus.CHANGED;
    }

    public String toString() {
        return "Booking " + id + " | " + member.getName() + " | "
                + lesson.getDate() + " " + lesson.getTimeSlot().getName()
                + " | " + lesson.getExerciseType().getDisplayName()
                + " | Status: " + status;
    }
}
