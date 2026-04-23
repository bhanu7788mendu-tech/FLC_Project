package flc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for report-related calculations in FLCSystem used by ReportManager:
 * getAttendeeCount, getAverageRating, and getIncomeByExerciseTypeForMonth.
 */
class ReportManagerTest {

    private FLCSystem system;
    private Lesson yogaMay;
    private Lesson zumbaMay;
    private Member alice;
    private Member bob;
    private Member carol;

    @BeforeEach
    void setUp() {
        system = new FLCSystem();

        alice = new Member(1, "Alice Johnson");
        bob   = new Member(2, "Bob Smith");
        carol = new Member(3, "Carol Williams");
        system.addMember(alice);
        system.addMember(bob);
        system.addMember(carol);

        yogaMay  = new Lesson(1, ExerciseType.YOGA,  "Saturday", TimeSlot.MORNING,   1, 5, "Sat 03 May");
        zumbaMay = new Lesson(2, ExerciseType.ZUMBA, "Saturday", TimeSlot.AFTERNOON, 1, 5, "Sat 03 May");
        system.addLesson(yogaMay);
        system.addLesson(zumbaMay);
    }

    @Test
    void testGetAttendeeCount_onlyCountsAttended() {
        // Alice books and attends; Bob only books
        Booking b1 = system.bookLesson(alice, yogaMay);
        system.attendLesson(b1, "Great session!", 4);

        Booking b2 = system.bookLesson(bob, yogaMay);
        // Bob does not attend

        assertEquals(1, system.getAttendeeCount(yogaMay),
                "Only attended bookings should be counted in the attendee count.");
    }

    @Test
    void testGetAverageRating_correctAverage() {
        Booking b1 = system.bookLesson(alice, yogaMay);
        system.attendLesson(b1, "Loved it!", 5);

        Booking b2 = system.bookLesson(bob, yogaMay);
        system.attendLesson(b2, "Pretty good.", 3);

        double avg = system.getAverageRating(yogaMay);
        assertEquals(4.0, avg, 0.001,
                "Average of ratings 5 and 3 should be 4.0.");
    }

    @Test
    void testGetAverageRating_returnsZeroWithNoReviews() {
        double avg = system.getAverageRating(yogaMay);
        assertEquals(0.0, avg, 0.001,
                "Average rating should be 0.0 when no reviews exist.");
    }

    @Test
    void testGetIncomeByExerciseType_correctTotal() {
        // Alice attends Yoga (£10), Bob attends Zumba (£12), Carol attends Yoga (£10)
        Booking b1 = system.bookLesson(alice, yogaMay);
        system.attendLesson(b1, "Relaxing!", 4);

        Booking b2 = system.bookLesson(bob, zumbaMay);
        system.attendLesson(b2, "Fun!", 5);

        Booking b3 = system.bookLesson(carol, yogaMay);
        system.attendLesson(b3, "Good class.", 3);

        Map<ExerciseType, Double> income = system.getIncomeByExerciseTypeForMonth(5);

        assertEquals(20.0, income.get(ExerciseType.YOGA),   0.001, "Yoga income should be £20 (2 x £10).");
        assertEquals(12.0, income.get(ExerciseType.ZUMBA),  0.001, "Zumba income should be £12 (1 x £12).");
        assertEquals(0.0,  income.get(ExerciseType.BOX_FIT), 0.001, "Box Fit income should be £0 (none attended).");
    }

    @Test
    void testGetIncomeByExerciseType_excludesNonAttended() {
        // Alice books but does NOT attend
        system.bookLesson(alice, yogaMay);

        Map<ExerciseType, Double> income = system.getIncomeByExerciseTypeForMonth(5);

        assertEquals(0.0, income.get(ExerciseType.YOGA), 0.001,
                "Unattended bookings should not contribute to income.");
    }
}
