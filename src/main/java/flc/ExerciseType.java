package flc;

public enum ExerciseType {
    YOGA("Yoga", 10.00),
    ZUMBA("Zumba", 12.00),
    AQUACISE("Aquacise", 15.00),
    BOX_FIT("Box Fit", 11.00),
    BODY_BLITZ("Body Blitz", 13.00);

    private final String displayName;
    private final double price;

    ExerciseType(String displayName, double price) {
        this.displayName = displayName;
        this.price = price;
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
