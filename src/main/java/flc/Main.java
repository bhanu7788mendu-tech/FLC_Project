package flc;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static FLCSystem system = new FLCSystem();
    static ReportManager reportManager = new ReportManager(system);
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DataInitializer.populate(system);

        System.out.println("Welcome to Furzefield Leisure Centre");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            if (choice == 1) {
                bookLesson();
            } else if (choice == 2) {
                changeBooking();
            } else if (choice == 3) {
                cancelBooking();
            } else if (choice == 4) {
                attendLesson();
            } else if (choice == 5) {
                monthlyLessonReport();
            } else if (choice == 6) {
                monthlyChampionReport();
            } else if (choice == 7) {
                viewMyBookings();
            } else if (choice == 8) {
                System.out.println("Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid option, please enter 1-8.");
            }
        }
        sc.close();
    }

    static void printMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Book a group exercise lesson");
        System.out.println("2. Change a booking");
        System.out.println("3. Cancel a booking");
        System.out.println("4. Attend a lesson");
        System.out.println("5. Monthly lesson report");
        System.out.println("6. Monthly champion exercise type report");
        System.out.println("7. View my bookings");
        System.out.println("8. Exit");
    }

    // ---- 1. Book a lesson ----

    static void bookLesson() {
        System.out.println("\n-- Book a Group Exercise Lesson --");

        Member member = selectMember();
        if (member == null) return;

        System.out.println("\nHow do you want to view the timetable?");
        System.out.println("1. By day (Saturday or Sunday)");
        System.out.println("2. By exercise type");
        int choice = readInt("Enter choice: ");

        ArrayList<Lesson> lessonList;

        if (choice == 1) {
            String day = selectDay();
            if (day == null) return;
            lessonList = system.getLessonsByDay(day);
        } else if (choice == 2) {
            ExerciseType type = selectExerciseType();
            if (type == null) return;
            lessonList = system.getLessonsByExerciseType(type);
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        if (lessonList.size() == 0) {
            System.out.println("No lessons found.");
            return;
        }

        printLessons(lessonList);

        int lessonId = readInt("Enter lesson number to book (0 to go back): ");
        if (lessonId == 0) return;

        Lesson lesson = system.getLessonById(lessonId);
        if (lesson == null) {
            System.out.println("Lesson not found.");
            return;
        }

        // make sure the chosen lesson was actually in the list shown above
        boolean inList = false;
        for (Lesson l : lessonList) {
            if (l.getId() == lessonId) {
                inList = true;
                break;
            }
        }
        if (!inList) {
            System.out.println("Please choose a lesson from the list shown above.");
            return;
        }

        Booking booking = system.bookLesson(member, lesson);
        if (booking == null) {
            if (lesson.isFull()) {
                System.out.println("Booking failed - lesson is full (max 4 members).");
            } else {
                System.out.println("Booking failed - duplicate booking or time conflict.");
            }
        } else {
            System.out.println("Booking successful! Your booking number is " + booking.getId());
        }
    }

    // ---- 2. Change a booking ----

    static void changeBooking() {
        System.out.println("\n-- Change a Booking --");

        Member member = selectMember();
        if (member == null) return;

        ArrayList<Booking> active = system.getActiveBookingsForMember(member);
        if (active.size() == 0) {
            System.out.println("You have no active bookings to change.");
            return;
        }

        System.out.println("\nYour active bookings:");
        for (Booking b : active) {
            System.out.println(b);
        }

        int bookingId = readInt("Enter booking number to change (0 to go back): ");
        if (bookingId == 0) return;

        Booking booking = system.getBookingById(bookingId);
        if (booking == null || booking.getMember().getId() != member.getId()) {
            System.out.println("Booking not found for this member.");
            return;
        }
        if (!booking.isActive()) {
            System.out.println("This booking cannot be changed.");
            return;
        }

        System.out.println("\nSelect a new lesson - view by:");
        System.out.println("1. By day (Saturday or Sunday)");
        System.out.println("2. By exercise type");
        int choice = readInt("Enter choice: ");

        ArrayList<Lesson> lessonList;

        if (choice == 1) {
            String day = selectDay();
            if (day == null) return;
            lessonList = system.getLessonsByDay(day);
        } else if (choice == 2) {
            ExerciseType type = selectExerciseType();
            if (type == null) return;
            lessonList = system.getLessonsByExerciseType(type);
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        printLessons(lessonList);

        int newLessonId = readInt("Enter new lesson number (0 to go back): ");
        if (newLessonId == 0) return;

        Lesson newLesson = system.getLessonById(newLessonId);
        if (newLesson == null) {
            System.out.println("Lesson not found.");
            return;
        }

        // make sure the chosen lesson was actually in the list shown above
        boolean inList = false;
        for (Lesson l : lessonList) {
            if (l.getId() == newLessonId) {
                inList = true;
                break;
            }
        }
        if (!inList) {
            System.out.println("Please choose a lesson from the list shown above.");
            return;
        }

        boolean changed = system.changeBooking(booking, newLesson);
        if (changed) {
            System.out.println("Booking " + booking.getId() + " changed successfully to "
                    + newLesson.getDate() + " " + newLesson.getTimeSlot().getName()
                    + " " + newLesson.getExerciseType().getDisplayName());
        } else {
            if (newLesson.isFull()) {
                System.out.println("Change failed - that lesson is full.");
            } else {
                System.out.println("Change failed - duplicate booking, same lesson, or time conflict.");
            }
        }
    }

    // ---- 3. Cancel a booking ----

    static void cancelBooking() {
        System.out.println("\n-- Cancel a Booking --");

        Member member = selectMember();
        if (member == null) return;

        ArrayList<Booking> active = system.getActiveBookingsForMember(member);
        if (active.size() == 0) {
            System.out.println("You have no active bookings to cancel.");
            return;
        }

        System.out.println("\nYour active bookings:");
        for (Booking b : active) {
            System.out.println(b);
        }

        int bookingId = readInt("Enter booking number to cancel (0 to go back): ");
        if (bookingId == 0) return;

        Booking booking = system.getBookingById(bookingId);
        if (booking == null || booking.getMember().getId() != member.getId()) {
            System.out.println("Booking not found for this member.");
            return;
        }

        boolean cancelled = system.cancelBooking(booking);
        if (cancelled) {
            System.out.println("Booking " + booking.getId() + " cancelled successfully.");
        } else {
            System.out.println("Cancellation failed - booking is already attended or cancelled.");
        }
    }

    // ---- 4. Attend a lesson ----

    static void attendLesson() {
        System.out.println("\n-- Attend a Lesson --");

        Member member = selectMember();
        if (member == null) return;

        ArrayList<Booking> active = system.getActiveBookingsForMember(member);
        if (active.size() == 0) {
            System.out.println("You have no active bookings to attend.");
            return;
        }

        System.out.println("\nYour active bookings:");
        for (Booking b : active) {
            System.out.println(b);
        }

        int bookingId = readInt("Enter booking number to attend (0 to go back): ");
        if (bookingId == 0) return;

        Booking booking = system.getBookingById(bookingId);
        if (booking == null || booking.getMember().getId() != member.getId()) {
            System.out.println("Booking not found for this member.");
            return;
        }
        if (!booking.isActive()) {
            System.out.println("This booking is not active.");
            return;
        }

        System.out.print("Write a short review: ");
        String comment = sc.nextLine().trim();
        if (comment.isEmpty()) {
            comment = "No comment.";
        }

        int rating = 0;
        while (rating < 1 || rating > 5) {
            rating = readInt("Give a rating (1=Very dissatisfied, 2=Dissatisfied, 3=Ok, 4=Satisfied, 5=Very Satisfied): ");
            if (rating < 1 || rating > 5) {
                System.out.println("Please enter a number between 1 and 5.");
            }
        }

        boolean done = system.attendLesson(booking, comment, rating);
        if (done) {
            System.out.println("Lesson attended. Review saved. Thank you!");
        } else {
            System.out.println("Could not mark as attended.");
        }
    }

    // ---- 5. Monthly lesson report ----

    static void monthlyLessonReport() {
        System.out.println("\n-- Monthly Lesson Report --");
        int month = readMonth();
        if (month == -1) return;
        reportManager.printMonthlyLessonReport(month);
    }

    // ---- 6. Monthly champion report ----

    static void monthlyChampionReport() {
        System.out.println("\n-- Monthly Champion Exercise Type Report --");
        int month = readMonth();
        if (month == -1) return;
        reportManager.printMonthlyChampionReport(month);
    }

    // ---- 7. View my bookings ----

    static void viewMyBookings() {
        System.out.println("\n-- View My Bookings --");

        Member member = selectMember();
        if (member == null) return;

        ArrayList<Booking> bookings = member.getBookings();
        if (bookings.size() == 0) {
            System.out.println("No bookings found for " + member.getName());
            return;
        }

        System.out.println("\nBookings for " + member.getName() + ":");
        for (Booking b : bookings) {
            System.out.println(b);
            if (b.getReview() != null) {
                System.out.println("  Review: " + b.getReview());
            }
        }
    }

    // ---- shared helpers ----

    static Member selectMember() {
        System.out.println("\nMembers:");
        for (Member m : system.getMembers()) {
            System.out.println(m);
        }
        int id = readInt("Enter member number (0 to go back): ");
        if (id == 0) return null;
        Member m = system.getMemberById(id);
        if (m == null) {
            System.out.println("Member not found.");
        }
        return m;
    }

    static String selectDay() {
        System.out.println("1. Saturday");
        System.out.println("2. Sunday");
        int choice = readInt("Enter choice: ");
        if (choice == 1) return "Saturday";
        if (choice == 2) return "Sunday";
        System.out.println("Invalid choice.");
        return null;
    }

    static ExerciseType selectExerciseType() {
        ExerciseType[] types = ExerciseType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getDisplayName() + " (£" + types[i].getPrice() + ")");
        }
        int choice = readInt("Enter choice: ");
        if (choice < 1 || choice > types.length) {
            System.out.println("Invalid choice.");
            return null;
        }
        return types[choice - 1];
    }

    static void printLessons(ArrayList<Lesson> list) {
        System.out.println();
        for (Lesson l : list) {
            System.out.println(l);
        }
    }

    static int readMonth() {
        System.out.println("Available months: 5 (May), 6 (June)");
        int month = readInt("Enter month number (0 to go back): ");
        if (month == 0) return -1;
        if (month < 1 || month > 12) {
            System.out.println("Invalid month.");
            return -1;
        }
        return month;
    }

    // reads an integer from input - strips leading letters like M, B, L
    // so the user can type "3", "003", "M003" and they all work
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            // find where the digits start
            int start = 0;
            while (start < input.length() && !Character.isDigit(input.charAt(start))) {
                start++;
            }

            if (start < input.length()) {
                try {
                    return Integer.parseInt(input.substring(start));
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }
            } else {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
