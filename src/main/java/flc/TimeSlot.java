package flc;

public enum TimeSlot {
    MORNING("Morning", "09:00"),
    AFTERNOON("Afternoon", "13:00"),
    EVENING("Evening", "18:00");

    private final String name;
    private final String time;

    TimeSlot(String name, String time) {
        this.name = name;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public String getTime() {
        return time;
    }

    @Override
    public String toString() {
        return name + " (" + time + ")";
    }
}
