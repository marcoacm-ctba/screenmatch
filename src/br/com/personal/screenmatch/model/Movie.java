package br.com.personal.screenmatch.model;

public class Movie {
    private String title;
    private int releaseYear;
    private int runtimeInMinutes;
    private boolean includedInPlan;
    private double sumOfRatings;
    private int amountRatings;

    public Movie(String title, int releaseYear, int runtimeInMinutes, boolean includedInPlan) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.runtimeInMinutes = runtimeInMinutes;
        this.includedInPlan = includedInPlan;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public int getRuntimeInMinutes() {
        return runtimeInMinutes;
    }

    public void setRuntimeInMinutes(int runtimeInMinutes) {
        this.runtimeInMinutes = runtimeInMinutes;
    }

    public boolean isIncludedInPlan() {
        return includedInPlan;
    }

    public void setIncludedInPlan(boolean includedInPlan) {
        this.includedInPlan = includedInPlan;
    }

    public int getAmountRatings() {
        return amountRatings;
    }

    public void showDetails() {
        IO.println("Title: " + title);
        IO.println("Release Year: " + releaseYear);
        IO.println("Runtime in minutes: " + runtimeInMinutes);
        IO.println("Included in your plan: " + includedInPlan);
    }

    public void rate(double rating) {
        sumOfRatings += rating;
        amountRatings++;
    }

    public double averageRating() {
        return sumOfRatings / amountRatings;
    }
}
