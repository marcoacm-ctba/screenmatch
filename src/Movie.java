import java.time.Duration;

public class Movie {
    String title;
    int releaseYear;
    int runtimeInMinutes;
    boolean includedInPlan;
    double sumOfRatings;
    int amountRatings;

    public Movie(String title, int releaseYear, int runtimeInMinutes, boolean includedInPlan) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.runtimeInMinutes = runtimeInMinutes;
        this.includedInPlan = includedInPlan;
    }

    public void showDetails() {
        System.out.println("Title: " + title);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Runtime in minutes: " + runtimeInMinutes);
        System.out.println("Included in your plan: " + includedInPlan);
    }

    public void rate(double rating) {
        sumOfRatings += rating;
        amountRatings++;
    }

    public double averageRating() {
        return sumOfRatings / amountRatings;
    }
}
