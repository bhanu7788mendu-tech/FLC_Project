package flc;

import java.util.ArrayList;

public class Lesson {

    public static final int MAX_CAPACITY = 4;

    private int id;
    private ExerciseType exerciseType;
    private String day;
    private TimeSlot timeSlot;
    private int weekNumber;
    private int month;
    private String date;
    private int bookedCount;
    private ArrayList<Member> bookedMembers;

    public Lesson(int id, ExerciseType exerciseType, String day,
                  TimeSlot timeSlot, int weekNumber, int month, String date) {
        this.id = id;
        this.exerciseType = exerciseType;
        this.day = day;
        this.timeSlot = timeSlot;
        this.weekNumber = weekNumber;
        this.month = month;
        this.date = date;
        this.bookedCount = 0;
        this.bookedMembers = new ArrayList<Member>();
    }

    public int getId() { return id; }
    public ExerciseType getExerciseType() { return exerciseType; }
    public String getDay() { return day; }
    public TimeSlot getTimeSlot() { return timeSlot; }
    public int getWeekNumber() { return weekNumber; }
    public int getMonth() { return month; }
    public String getDate() { return date; }
    public int getBookedCount() { return bookedCount; }
    public int getAvailableSpaces() { return MAX_CAPACITY - bookedCount; }
    public boolean isFull() { return bookedCount >= MAX_CAPACITY; }
    public double getPrice() { return exerciseType.getPrice(); }
    public ArrayList<Member> getBookedMembers() { return bookedMembers; }

    public boolean addMember(Member m) {
        if (isFull()) {
            return false;
        }
        bookedMembers.add(m);
        bookedCount++;
        return true;
    }

    public boolean removeMember(Member m) {
        boolean removed = bookedMembers.remove(m);
        if (removed) {
            bookedCount--;
        }
        return removed;
    }

    public String toString() {
        return id + " | " + date + " | " + timeSlot.getName() + " | "
                + exerciseType.getDisplayName() + " | £" + exerciseType.getPrice()
                + " | spaces left: " + getAvailableSpaces();
    }
}
