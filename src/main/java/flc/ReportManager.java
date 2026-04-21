package flc;

import java.util.ArrayList;
import java.util.HashMap;

public class ReportManager {

    private FLCSystem system;

    public ReportManager(FLCSystem system) {
        this.system = system;
    }

    // prints attendance and average rating for every lesson in the given month
    public void printMonthlyLessonReport(int month) {
        ArrayList<Lesson> lessons = system.getLessonsByMonth(month);

        if (lessons.size() == 0) {
            System.out.println("No lessons found for month " + month + ".");
            return;
        }

        System.out.println("\nMonthly Lesson Report - " + monthName(month));
        System.out.println("---------------------------------------------");

        for (Lesson l : lessons) {
            int attended = system.getAttendeeCount(l);
            double avg = system.getAverageRating(l);

            System.out.println("Lesson " + l.getId() + " | " + l.getDate()
                    + " | " + l.getTimeSlot().getName()
                    + " | " + l.getExerciseType().getDisplayName());

            if (attended == 0) {
                System.out.println("  Attended: 0   Average Rating: N/A");
            } else {
                // round to 1 decimal place
                double rounded = Math.round(avg * 10.0) / 10.0;
                System.out.println("  Attended: " + attended + "   Average Rating: " + rounded + "/5");
            }
        }
        System.out.println("---------------------------------------------");
    }

    // prints income per exercise type for the given month and shows the champion
    public void printMonthlyChampionReport(int month) {
        HashMap<ExerciseType, Double> income = system.getIncomeByExerciseTypeForMonth(month);

        System.out.println("\nMonthly Champion Exercise Type Report - " + monthName(month));
        System.out.println("---------------------------------------------");

        ExerciseType champion = null;
        double highest = -1;

        for (ExerciseType type : ExerciseType.values()) {
            double amount = income.get(type);
            System.out.println(type.getDisplayName() + ": £" + amount);
            if (amount > highest) {
                highest = amount;
                champion = type;
            }
        }

        System.out.println("---------------------------------------------");
        if (champion != null && highest > 0) {
            System.out.println("Champion: " + champion.getDisplayName() + " with £" + highest);
        } else {
            System.out.println("No attended lessons recorded for this month.");
        }
    }

    private String monthName(int month) {
        if (month == 1) return "January";
        if (month == 2) return "February";
        if (month == 3) return "March";
        if (month == 4) return "April";
        if (month == 5) return "May";
        if (month == 6) return "June";
        if (month == 7) return "July";
        if (month == 8) return "August";
        if (month == 9) return "September";
        if (month == 10) return "October";
        if (month == 11) return "November";
        if (month == 12) return "December";
        return "Month " + month;
    }
}
