package flc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the core business methods in FLCSystem:
 * bookLesson, changeBooking, cancelBooking, attendLesson.
 */
class FLCSystemTest {

    private FLCSystem system;
    private Member alice;
    private Member bob;
    private Lesson yoga;
    private Lesson zumba;

    @BeforeEach
    void setUp() {
        system = new FLCSystem();

        alice = new Member(1, "Alice Johnson");
        bob   = new Member(2, "Bob Smith");
        system.addMember(alice);
        system.addMember(bob);

        // Two lessons on the same date but different time slots
        yoga  = new Lesson(1, ExerciseType.YOGA,  "Saturday", TimeSlot.MORNING,   1, 5, "Sat 03 May");
        zumba = new Lesson(2, ExerciseType.ZUMBA, "Saturday", TimeSlot.AFTERNOON, 1, 5, "Sat 03 May");
        system.addLesson(yoga);
        system.addLesson(zumba);
    }

    // --- bookLesson ---

    @Test
    void testBookLesson_success() {
        Booking booking = system.bookLesson(alice, yoga);

        assertNotNull(booking, "Booking should succeed for a non-full lesson.");
        assertEquals(BookingStatus.BOOKED, booking.getStatus());
        assertEquals(1, yoga.getBookedCount(), "Lesson should record one booked member.");
    }

    @Test
    void testBookLesson_failsWhenLessonFull() {
        // Fill the lesson with 4 members
        for (int i = 3; i <= 6; i++) {
            Member m = new Member(i, "Member " + i);
            system.addMember(m);
            system.bookLesson(m, yoga);
        }

        Booking booking = system.bookLesson(alice, yoga);
        assertNull(booking, "Booking should fail when the lesson is full.");
    }

    @Test
    void testBookLesson_failsOnDuplicate() {
        system.bookLesson(alice, yoga);
        Booking duplicate = system.bookLesson(alice, yoga);

        assertNull(duplicate, "Duplicate booking for the same lesson should be rejected.");
    }

    @Test
    void testBookLesson_failsOnTimeConflict() {
        // Create a third lesson on the same date and time slot as yoga
        Lesson yogaClash = new Lesson(3, ExerciseType.BODY_BLITZ, "Saturday",
                TimeSlot.MORNING, 1, 5, "Sat 03 May");
        system.addLesson(yogaClash);

        system.bookLesson(alice, yoga);
        Booking clash = system.bookLesson(alice, yogaClash);

        assertNull(clash, "Booking should fail due to time conflict on the same date and slot.");
    }

    // --- changeBooking ---

    @Test
    void testChangeBooking_success() {
        Booking booking = system.bookLesson(alice, yoga);
        boolean changed = system.changeBooking(booking, zumba);

        assertTrue(changed, "Changing to a different, non-full lesson should succeed.");
        assertEquals(BookingStatus.CHANGED, booking.getStatus());
        assertEquals(zumba, booking.getLesson(), "Booking lesson should now be Zumba.");
        assertEquals(0, yoga.getBookedCount(), "Old lesson seat should be released.");
        assertEquals(1, zumba.getBookedCount(), "New lesson should have one booked member.");
    }

    @Test
    void testChangeBooking_failsWhenTargetFull() {
        // Fill zumba
        for (int i = 3; i <= 6; i++) {
            Member m = new Member(i, "Member " + i);
            system.addMember(m);
            system.bookLesson(m, zumba);
        }

        Booking booking = system.bookLesson(alice, yoga);
        boolean changed = system.changeBooking(booking, zumba);

        assertFalse(changed, "Change should fail when the target lesson is full.");
    }

    @Test
    void testChangeBooking_failsIfTargetAlreadyAttended() {
        // Alice attends yoga, then tries to change her zumba booking into yoga
        Booking yogaBooking = system.bookLesson(alice, yoga);
        system.attendLesson(yogaBooking, "Great class.", 5);

        Booking zumbaBooking = system.bookLesson(alice, zumba);
        boolean changed = system.changeBooking(zumbaBooking, yoga);

        assertFalse(changed, "Cannot change into a lesson the member already attended.");
    }

    // --- cancelBooking ---

    @Test
    void testCancelBooking_success() {
        Booking booking = system.bookLesson(alice, yoga);
        boolean cancelled = system.cancelBooking(booking);

        assertTrue(cancelled, "Cancelling an active booking should succeed.");
        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
        assertEquals(0, yoga.getBookedCount(), "Cancelled booking should release the lesson seat.");
    }

    @Test
    void testCancelBooking_failsIfAlreadyCancelled() {
        Booking booking = system.bookLesson(alice, yoga);
        system.cancelBooking(booking);
        boolean again = system.cancelBooking(booking);

        assertFalse(again, "Cancelling an already-cancelled booking should fail.");
    }

    // --- attendLesson ---

    @Test
    void testAttendLesson_success() {
        Booking booking = system.bookLesson(alice, yoga);
        boolean attended = system.attendLesson(booking, "Loved it!", 5);

        assertTrue(attended, "Attending an active booking should succeed.");
        assertEquals(BookingStatus.ATTENDED, booking.getStatus());
        assertNotNull(booking.getReview(), "Review should be stored after attending.");
        assertEquals(5, booking.getReview().getRating());
    }

    @Test
    void testAttendLesson_failsIfNotActive() {
        Booking booking = system.bookLesson(alice, yoga);
        system.cancelBooking(booking);
        boolean attended = system.attendLesson(booking, "Too late!", 3);

        assertFalse(attended, "Attending a cancelled booking should fail.");
    }

    @Test
    void testBookLesson_failsAfterAlreadyAttended() {
        Booking booking = system.bookLesson(alice, yoga);
        system.attendLesson(booking, "Good session.", 4);

        Booking rebooking = system.bookLesson(alice, yoga);
        assertNull(rebooking, "Should not be able to rebook a lesson already attended.");
    }

    @Test
    void testBookLesson_allowsRebookAfterCancelled() {
        Booking booking = system.bookLesson(alice, yoga);
        system.cancelBooking(booking);

        Booking rebooking = system.bookLesson(alice, yoga);
        assertNotNull(rebooking, "Should be allowed to rebook a lesson that was previously cancelled.");
    }
}
