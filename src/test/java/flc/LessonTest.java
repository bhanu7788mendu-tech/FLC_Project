package flc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the Lesson class, focusing on capacity management
 * (addMember / removeMember / isFull).
 */
class LessonTest {

    private Lesson lesson;

    @BeforeEach
    void setUp() {
        lesson = new Lesson(1, ExerciseType.YOGA, "Saturday",
                TimeSlot.MORNING, 1, 5, "Sat 03 May");
    }

    @Test
    void testInitialAvailableSpaces() {
        assertEquals(4, lesson.getAvailableSpaces(),
                "A new lesson should have 4 available spaces.");
        assertFalse(lesson.isFull(), "A new lesson should not be full.");
    }

    @Test
    void testAddMember_reducesAvailableSpaces() {
        Member m = new Member(1, "Alice Johnson");
        boolean added = lesson.addMember(m);

        assertTrue(added, "Adding a member to a non-full lesson should succeed.");
        assertEquals(3, lesson.getAvailableSpaces(),
                "Available spaces should decrease by 1 after adding a member.");
    }

    @Test
    void testLesson_isFullAfterFourMembers() {
        for (int i = 1; i <= 4; i++) {
            lesson.addMember(new Member(i, "Member " + i));
        }
        assertTrue(lesson.isFull(), "Lesson should be full after 4 members are added.");
        assertEquals(0, lesson.getAvailableSpaces());
    }

    @Test
    void testAddMember_failsWhenFull() {
        for (int i = 1; i <= 4; i++) {
            lesson.addMember(new Member(i, "Member " + i));
        }
        Member extra = new Member(5, "Extra Member");
        boolean added = lesson.addMember(extra);

        assertFalse(added, "Adding a 5th member to a full lesson should fail.");
        assertEquals(4, lesson.getBookedCount(), "Booked count should remain 4.");
    }

    @Test
    void testRemoveMember_increasesAvailableSpaces() {
        Member m = new Member(1, "Alice Johnson");
        lesson.addMember(m);
        assertEquals(3, lesson.getAvailableSpaces());

        boolean removed = lesson.removeMember(m);

        assertTrue(removed, "Removing an existing member should succeed.");
        assertEquals(4, lesson.getAvailableSpaces(),
                "Available spaces should return to 4 after removal.");
    }
}
