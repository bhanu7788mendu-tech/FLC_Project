package flc;

public class Review {

    private final String comment;
    private final int rating;   // 1-5

    public Review(String comment, int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }
        this.comment = comment;
        this.rating = rating;
    }

    public String getComment() { return comment; }
    public int getRating() { return rating; }

    public String getRatingDescription() {
        switch (rating) {
            case 1: return "Very dissatisfied";
            case 2: return "Dissatisfied";
            case 3: return "Ok";
            case 4: return "Satisfied";
            case 5: return "Very Satisfied";
            default: return "Unknown";
        }
    }

    @Override
    public String toString() {
        return String.format("Rating: %d/5 (%s) | \"%s\"", rating, getRatingDescription(), comment);
    }
}
