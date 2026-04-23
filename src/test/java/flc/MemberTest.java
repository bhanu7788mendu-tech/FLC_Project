package flc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the Member class, focusing on the addBooking / getBookings behaviour.
 */
class MemberTest {

    private Member member;

    @BeforeEach
    void setUp() {
        member = new Member(1, "Alice Johnson");
    }

    @Test
    void testGetBookings_initiallyEmpty() {
        assertTrue(member.getBookings().isEmpty(),
                "A newly created member should have no bookings.");
    }

    @Test
    void testAddBooking_bookingAppearsInList() {
        Lesson lesson = new Lesson(1, ExerciseType.YOGA, "Saturday",
                TimeSlot.MORNING, 1, 5, "Sat 03 May");
        Booking booking = new Booking(1, member, lesson);

        member.addBooking(booking);

        List<Booking> bookings = member.getBookings();
        assertEquals(1, bookings.size(), "Member should have exactly one booking.");
        assertEquals(booking, bookings.get(0), "Booking stored should be the one that was added.");
    }

    @Test
    void testAddBooking_multipleBookings() {
        Lesson l1 = new Lesson(1, ExerciseType.YOGA,  "Saturday", TimeSlot.MORNING,   1, 5, "Sat 03 May");
        Lesson l2 = new Lesson(2, ExerciseType.ZUMBA, "Saturday", TimeSlot.AFTERNOON, 1, 5, "Sat 03 May");
        Booking b1 = new Booking(1, member, l1);
        Booking b2 = new Booking(2, member, l2);

        member.addBooking(b1);
        member.addBooking(b2);

        assertEquals(2, member.getBookings().size(),
                "Member should have two bookings after adding two.");
    }
}
