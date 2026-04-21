package flc;

/**
 * Pre-loads all sample data into the FLCSystem:
 *   - 10 pre-registered members
 *   - 48 lessons (8 weekends x 2 days x 3 time slots) across May and June
 *   - 29 attended bookings with reviews (spread over both months)
 *   - Several active (BOOKED) bookings to demonstrate change/cancel flows
 */
public class DataInitializer {

    public static void populate(FLCSystem system) {
        addMembers(system);
        addLessons(system);
        addPreloadedBookings(system);
    }

    // -----------------------------------------------------------------------
    // 10 pre-registered members
    // -----------------------------------------------------------------------
    private static void addMembers(FLCSystem system) {
        system.addMember(new Member(1,  "Alice Johnson"));
        system.addMember(new Member(2,  "Bob Smith"));
        system.addMember(new Member(3,  "Carol Williams"));
        system.addMember(new Member(4,  "David Brown"));
        system.addMember(new Member(5,  "Emma Davis"));
        system.addMember(new Member(6,  "Frank Wilson"));
        system.addMember(new Member(7,  "Grace Moore"));
        system.addMember(new Member(8,  "Henry Taylor"));
        system.addMember(new Member(9,  "Isabella Anderson"));
        system.addMember(new Member(10, "James Thomas"));
    }

    // -----------------------------------------------------------------------
    // 48 lessons across 8 weekends (May weeks 1-4, June weeks 5-8)
    //
    // Exercise price list:
    //   Yoga       £10.00
    //   Zumba      £12.00
    //   Aquacise   £15.00
    //   Box Fit    £11.00
    //   Body Blitz £13.00
    //
    // Time slots: Morning (09:00), Afternoon (13:00), Evening (18:00)
    // -----------------------------------------------------------------------
    private static void addLessons(FLCSystem system) {
        // Aliases for brevity
        ExerciseType Y  = ExerciseType.YOGA;
        ExerciseType Z  = ExerciseType.ZUMBA;
        ExerciseType AQ = ExerciseType.AQUACISE;
        ExerciseType BF = ExerciseType.BOX_FIT;
        ExerciseType BB = ExerciseType.BODY_BLITZ;

        TimeSlot M = TimeSlot.MORNING;
        TimeSlot A = TimeSlot.AFTERNOON;
        TimeSlot E = TimeSlot.EVENING;

        int id = 1;

        // ---- WEEK 1: Sat 03 May / Sun 04 May ----
        system.addLesson(new Lesson(id++, Y,  "Saturday", M, 1, 5, "Sat 03 May"));
        system.addLesson(new Lesson(id++, Z,  "Saturday", A, 1, 5, "Sat 03 May"));
        system.addLesson(new Lesson(id++, AQ, "Saturday", E, 1, 5, "Sat 03 May"));
        system.addLesson(new Lesson(id++, BF, "Sunday",   M, 1, 5, "Sun 04 May"));
        system.addLesson(new Lesson(id++, BB, "Sunday",   A, 1, 5, "Sun 04 May"));
        system.addLesson(new Lesson(id++, Y,  "Sunday",   E, 1, 5, "Sun 04 May"));

        // ---- WEEK 2: Sat 10 May / Sun 11 May ----
        system.addLesson(new Lesson(id++, Z,  "Saturday", M, 2, 5, "Sat 10 May"));
        system.addLesson(new Lesson(id++, AQ, "Saturday", A, 2, 5, "Sat 10 May"));
        system.addLesson(new Lesson(id++, BF, "Saturday", E, 2, 5, "Sat 10 May"));
        system.addLesson(new Lesson(id++, BB, "Sunday",   M, 2, 5, "Sun 11 May"));
        system.addLesson(new Lesson(id++, Y,  "Sunday",   A, 2, 5, "Sun 11 May"));
        system.addLesson(new Lesson(id++, Z,  "Sunday",   E, 2, 5, "Sun 11 May"));

        // ---- WEEK 3: Sat 17 May / Sun 18 May ----
        system.addLesson(new Lesson(id++, AQ, "Saturday", M, 3, 5, "Sat 17 May"));
        system.addLesson(new Lesson(id++, BF, "Saturday", A, 3, 5, "Sat 17 May"));
        system.addLesson(new Lesson(id++, BB, "Saturday", E, 3, 5, "Sat 17 May"));
        system.addLesson(new Lesson(id++, Y,  "Sunday",   M, 3, 5, "Sun 18 May"));
        system.addLesson(new Lesson(id++, Z,  "Sunday",   A, 3, 5, "Sun 18 May"));
        system.addLesson(new Lesson(id++, AQ, "Sunday",   E, 3, 5, "Sun 18 May"));

        // ---- WEEK 4: Sat 24 May / Sun 25 May ----
        system.addLesson(new Lesson(id++, BF, "Saturday", M, 4, 5, "Sat 24 May"));
        system.addLesson(new Lesson(id++, BB, "Saturday", A, 4, 5, "Sat 24 May"));
        system.addLesson(new Lesson(id++, Y,  "Saturday", E, 4, 5, "Sat 24 May"));
        system.addLesson(new Lesson(id++, Z,  "Sunday",   M, 4, 5, "Sun 25 May"));
        system.addLesson(new Lesson(id++, AQ, "Sunday",   A, 4, 5, "Sun 25 May"));
        system.addLesson(new Lesson(id++, BF, "Sunday",   E, 4, 5, "Sun 25 May"));

        // ---- WEEK 5: Sat 07 Jun / Sun 08 Jun ----
        system.addLesson(new Lesson(id++, BB, "Saturday", M, 5, 6, "Sat 07 Jun"));
        system.addLesson(new Lesson(id++, Y,  "Saturday", A, 5, 6, "Sat 07 Jun"));
        system.addLesson(new Lesson(id++, Z,  "Saturday", E, 5, 6, "Sat 07 Jun"));
        system.addLesson(new Lesson(id++, AQ, "Sunday",   M, 5, 6, "Sun 08 Jun"));
        system.addLesson(new Lesson(id++, BF, "Sunday",   A, 5, 6, "Sun 08 Jun"));
        system.addLesson(new Lesson(id++, BB, "Sunday",   E, 5, 6, "Sun 08 Jun"));

        // ---- WEEK 6: Sat 14 Jun / Sun 15 Jun ----
        system.addLesson(new Lesson(id++, Y,  "Saturday", M, 6, 6, "Sat 14 Jun"));
        system.addLesson(new Lesson(id++, AQ, "Saturday", A, 6, 6, "Sat 14 Jun"));
        system.addLesson(new Lesson(id++, BF, "Saturday", E, 6, 6, "Sat 14 Jun"));
        system.addLesson(new Lesson(id++, Z,  "Sunday",   M, 6, 6, "Sun 15 Jun"));
        system.addLesson(new Lesson(id++, BB, "Sunday",   A, 6, 6, "Sun 15 Jun"));
        system.addLesson(new Lesson(id++, Y,  "Sunday",   E, 6, 6, "Sun 15 Jun"));

        // ---- WEEK 7: Sat 21 Jun / Sun 22 Jun ----
        system.addLesson(new Lesson(id++, Z,  "Saturday", M, 7, 6, "Sat 21 Jun"));
        system.addLesson(new Lesson(id++, BF, "Saturday", A, 7, 6, "Sat 21 Jun"));
        system.addLesson(new Lesson(id++, BB, "Saturday", E, 7, 6, "Sat 21 Jun"));
        system.addLesson(new Lesson(id++, AQ, "Sunday",   M, 7, 6, "Sun 22 Jun"));
        system.addLesson(new Lesson(id++, Y,  "Sunday",   A, 7, 6, "Sun 22 Jun"));
        system.addLesson(new Lesson(id++, Z,  "Sunday",   E, 7, 6, "Sun 22 Jun"));

        // ---- WEEK 8: Sat 28 Jun / Sun 29 Jun ----
        system.addLesson(new Lesson(id++, AQ, "Saturday", M, 8, 6, "Sat 28 Jun"));
        system.addLesson(new Lesson(id++, BB, "Saturday", A, 8, 6, "Sat 28 Jun"));
        system.addLesson(new Lesson(id++, Y,  "Saturday", E, 8, 6, "Sat 28 Jun"));
        system.addLesson(new Lesson(id++, BF, "Sunday",   M, 8, 6, "Sun 29 Jun"));
        system.addLesson(new Lesson(id++, Z,  "Sunday",   A, 8, 6, "Sun 29 Jun"));
        system.addLesson(new Lesson(id,   AQ, "Sunday",   E, 8, 6, "Sun 29 Jun"));
    }

    // -----------------------------------------------------------------------
    // Pre-loaded bookings: 29 attended (with reviews) + 6 active (BOOKED)
    // -----------------------------------------------------------------------
    private static void addPreloadedBookings(FLCSystem system) {

        // Convenience lookup
        Member m1  = system.getMemberById(1);
        Member m2  = system.getMemberById(2);
        Member m3  = system.getMemberById(3);
        Member m4  = system.getMemberById(4);
        Member m5  = system.getMemberById(5);
        Member m6  = system.getMemberById(6);
        Member m7  = system.getMemberById(7);
        Member m8  = system.getMemberById(8);
        Member m9  = system.getMemberById(9);
        Member m10 = system.getMemberById(10);

        // L1  = Sat 03 May Morning  Yoga
        // L2  = Sat 03 May Aft      Zumba
        // L4  = Sun 04 May Morning  Box Fit
        // L5  = Sun 04 May Aft      Body Blitz
        // L7  = Sat 10 May Morning  Zumba
        // L10 = Sun 11 May Morning  Body Blitz
        // L11 = Sun 11 May Aft      Yoga
        // L13 = Sat 17 May Morning  Aquacise
        // L19 = Sat 24 May Morning  Box Fit
        // L25 = Sat 07 Jun Morning  Body Blitz
        // L31 = Sat 14 Jun Morning  Yoga
        // L34 = Sun 15 Jun Morning  Zumba

        // --- 29 attended bookings with reviews ---

        // L1: Yoga Sat 03 May — members 1,2,3
        attend(system, m1, 1,  4, "Great stretching session, very relaxing!");
        attend(system, m2, 1,  5, "Loved the instructor, will come back!");
        attend(system, m3, 1,  3, "Decent class but a bit slow-paced.");

        // L2: Zumba Sat 03 May — members 4,5,6
        attend(system, m4, 2,  5, "So much fun, brilliant energy!");
        attend(system, m5, 2,  4, "Great workout, loved the music.");
        attend(system, m6, 2,  4, "Really enjoyed it, good atmosphere.");

        // L4: Box Fit Sun 04 May — members 7,8,9
        attend(system, m7, 4,  5, "Intense and challenging, exactly what I needed.");
        attend(system, m8, 4,  3, "Good workout but I found it very tough.");
        attend(system, m9, 4,  4, "Loved the pace, will book again.");

        // L5: Body Blitz Sun 04 May — members 10,1,2
        attend(system, m10, 5, 5, "Amazing full-body workout!");
        attend(system, m1,  5, 4, "Hard but rewarding.");
        attend(system, m2,  5, 2, "A bit too intense for me personally.");

        // L7: Zumba Sat 10 May — members 3,4,5
        attend(system, m3, 7,  4, "High-energy and great fun!");
        attend(system, m4, 7,  5, "Best Zumba class I have attended here.");
        attend(system, m5, 7,  3, "Okay session, nothing special.");

        // L10: Body Blitz Sun 11 May — members 6,7
        attend(system, m6, 10, 4, "Tough but fair, good class.");
        attend(system, m7, 10, 5, "Excellent instructor, very motivating.");

        // L11: Yoga Sun 11 May — members 8,9,10
        attend(system, m8,  11, 4, "Very calming and well-structured.");
        attend(system, m9,  11, 5, "Perfect way to wind down the weekend.");
        attend(system, m10, 11, 3, "Good class, but room was a little cold.");

        // --- June attended bookings ---

        // L27: Zumba Sat 07 Jun Evening — members 4,5,6
        attend(system, m4, 27, 5, "Great evening class to end the week!");
        attend(system, m5, 27, 4, "Really fun, loved the instructor.");
        attend(system, m6, 27, 3, "Decent session, not my favourite.");

        // L28: Aquacise Sun 08 Jun Morning — members 7,8,9
        attend(system, m7, 28, 5, "Loved the water workout!");
        attend(system, m8, 28, 4, "Good exercise, different from the usual.");
        attend(system, m9, 28, 5, "Excellent class, very refreshing.");

        // L36: Yoga Sun 15 Jun Evening — members 1,2,10
        attend(system, m1,  36, 4, "Nice way to wind down the weekend.");
        attend(system, m2,  36, 3, "Quite good, a bit slow for my liking.");
        attend(system, m10, 36, 5, "Best yoga session I have had here!");

        // --- 6 active BOOKED bookings for demo purposes ---
        // These members have upcoming lessons they can change/cancel/attend

        book(system, m1,  13);  // Alice  → Aquacise  Sat 17 May Morning
        book(system, m2,  19);  // Bob    → Box Fit   Sat 24 May Morning
        book(system, m3,  25);  // Carol  → Body Blitz Sat 07 Jun Morning
        book(system, m4,  31);  // David  → Yoga      Sat 14 Jun Morning
        book(system, m5,  34);  // Emma   → Zumba     Sun 15 Jun Morning
        book(system, m6,  43);  // Frank  → Aquacise  Sat 28 Jun Morning
    }

    // -----------------------------------------------------------------------
    // Helpers to keep addPreloadedBookings readable
    // -----------------------------------------------------------------------

    private static void attend(FLCSystem system, Member member, int lessonId,
                                int rating, String comment) {
        Lesson lesson = system.getLessonById(lessonId);
        Booking booking = system.bookLesson(member, lesson);
        if (booking != null) {
            system.attendLesson(booking, comment, rating);
        }
    }

    private static void book(FLCSystem system, Member member, int lessonId) {
        Lesson lesson = system.getLessonById(lessonId);
        system.bookLesson(member, lesson);
    }
}
