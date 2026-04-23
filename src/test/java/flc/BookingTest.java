package flc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the Booking class, focusing on status transitions and isActive().
 */
class BookingTest {

    private Member member;
    private Lesson lesson;
    private Booking booking;

    @BeforeEach
    void setUp() {
        member  = new Member(1, "Bob Smith");
        lesson  = new Lesson(1, ExerciseType.ZUMBA, "Saturday",
                TimeSlot.AFTERNOON, 1, 5, "Sat 03 May");
        booking = new Booking(1, member, lesson);
    }

    @Test
    void testInitialStatus_isBooked() {
        assertEquals(BookingStatus.BOOKED, booking.getStatus(),
                "A new booking should have BOOKED status.");
    }

    @Test
    void testIsActive_trueWhenBooked() {
        assertTrue(booking.isActive(),
                "A BOOKED booking should be considered active.");
    }

    @Test
    void testIsActive_trueWhenChanged() {
        booking.setStatus(BookingStatus.CHANGED);
        assertTrue(booking.isActive(),
                "A CHANGED booking should still be considered active.");
    }

    @Test
    void testIsActive_falseWhenAttended() {
        booking.setStatus(BookingStatus.ATTENDED);
        assertFalse(booking.isActive(),
                "An ATTENDED booking should not be considered active.");
    }

    @Test
    void testIsActive_falseWhenCancelled() {
        booking.setStatus(BookingStatus.CANCELLED);
        assertFalse(booking.isActive(),
                "A CANCELLED booking should not be considered active.");
    }

    @Test
    void testSetReview_storesCorrectly() {
        Review review = new Review("Great class!", 5);
        booking.setReview(review);

        assertNotNull(booking.getReview());
        assertEquals(5, booking.getReview().getRating());
        assertEquals("Great class!", booking.getReview().getComment());
    }

    @Test
    void testReview_invalidRatingThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Review("test", 0));
        assertThrows(IllegalArgumentException.class, () -> new Review("test", 6));
    }
}
